package org.gnsg.v1.service;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import org.gnsg.v1.domain.Booking;
import org.gnsg.v1.domain.enumeration.BookingStatus;
import org.gnsg.v1.repository.BookingRepository;
import org.gnsg.v1.service.dto.BookingDTO;
import org.gnsg.v1.service.dto.LocationDTO;
import org.gnsg.v1.service.mapper.BookingMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link org.gnsg.v1.domain.Booking}.
 */
@Service
@Transactional
public class BookingService {

    private static final Logger LOG = LoggerFactory.getLogger(BookingService.class);

    private static final List<BookingStatus> SLOT_BLOCKING_STATUSES = List.of(BookingStatus.PENDING, BookingStatus.CONFIRMED);
    private static final DateTimeFormatter REFERENCE_DATE_FORMAT = DateTimeFormatter.BASIC_ISO_DATE;

    private final BookingRepository bookingRepository;

    private final BookingMapper bookingMapper;

    public BookingService(BookingRepository bookingRepository, BookingMapper bookingMapper) {
        this.bookingRepository = bookingRepository;
        this.bookingMapper = bookingMapper;
    }

    /**
     * Save a booking.
     *
     * @param bookingDTO the entity to save.
     * @return the persisted entity.
     */
    public BookingDTO save(BookingDTO bookingDTO) {
        LOG.debug("Request to save Booking : {}", bookingDTO);
        assertSlotAvailable(bookingDTO);
        ensureUniqueReferenceNo(bookingDTO);
        Booking booking = bookingMapper.toEntity(bookingDTO);
        booking = bookingRepository.save(booking);
        return bookingMapper.toDto(booking);
    }

    /**
     * Update a booking.
     *
     * @param bookingDTO the entity to save.
     * @return the persisted entity.
     */
    public BookingDTO update(BookingDTO bookingDTO) {
        LOG.debug("Request to update Booking : {}", bookingDTO);
        assertSlotAvailable(bookingDTO);
        ensureUniqueReferenceNo(bookingDTO);
        Booking booking = bookingMapper.toEntity(bookingDTO);
        booking = bookingRepository.save(booking);
        return bookingMapper.toDto(booking);
    }

    /**
     * Partially update a booking.
     *
     * @param bookingDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<BookingDTO> partialUpdate(BookingDTO bookingDTO) {
        LOG.debug("Request to partially update Booking : {}", bookingDTO);

        return bookingRepository
            .findById(bookingDTO.getId())
            .map(existingBooking -> {
                bookingMapper.partialUpdate(existingBooking, bookingDTO);
                assertSlotAvailable(bookingMapper.toDto(existingBooking));
                if (
                    existingBooking.getReferenceNo() == null ||
                    referenceNoExistsForAnotherBooking(existingBooking.getReferenceNo(), existingBooking.getId())
                ) {
                    existingBooking.setReferenceNo(nextReferenceNo(existingBooking.getBookingDate()));
                }

                return existingBooking;
            })
            .map(bookingRepository::save)
            .map(bookingMapper::toDto);
    }

    /**
     * Get all the bookings with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<BookingDTO> findAllWithEagerRelationships(Pageable pageable) {
        return bookingRepository.findAllWithEagerRelationships(pageable).map(bookingMapper::toDto);
    }

    /**
     * Get one booking by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<BookingDTO> findOne(Long id) {
        LOG.debug("Request to get Booking : {}", id);
        return bookingRepository.findOneWithEagerRelationships(id).map(bookingMapper::toDto);
    }

    /**
     * Delete the booking by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Booking : {}", id);
        bookingRepository.deleteById(id);
    }

    /**
     * Check whether a booking DTO can use its requested slot.
     *
     * A slot is unavailable when another non-archived PENDING or CONFIRMED booking overlaps the requested time
     * for the same location.
     *
     * @param bookingDTO booking details to check.
     * @return true when no conflicting booking exists.
     */
    @Transactional(readOnly = true)
    public boolean isSlotAvailable(BookingDTO bookingDTO) {
        if (bookingDTO == null) {
            return false;
        }

        return isSlotAvailable(bookingDTO.getId(), bookingDTO.getStartTime(), bookingDTO.getEndTime(), getLocationId(bookingDTO));
    }

    /**
     * Check whether a specific booking slot is available.
     *
     * @param excludedBookingId existing booking id to ignore during update checks.
     * @param startTime requested slot start.
     * @param endTime requested slot end.
     * @param locationId location id to check.
     * @return true when the slot does not conflict with active bookings.
     */
    @Transactional(readOnly = true)
    public boolean isSlotAvailable(Long excludedBookingId, ZonedDateTime startTime, ZonedDateTime endTime, Long locationId) {
        if (startTime == null || endTime == null || locationId == null || !startTime.isBefore(endTime)) {
            return false;
        }

        return !bookingRepository.existsConflictingBooking(excludedBookingId, startTime, endTime, locationId, SLOT_BLOCKING_STATUSES);
    }

    private void assertSlotAvailable(BookingDTO bookingDTO) {
        if (!isSlotAvailable(bookingDTO)) {
            throw new BookingSlotNotAvailableException();
        }
    }

    private Long getLocationId(BookingDTO bookingDTO) {
        LocationDTO location = bookingDTO.getLocation();
        return location != null ? location.getId() : null;
    }

    private void ensureUniqueReferenceNo(BookingDTO bookingDTO) {
        if (
            bookingDTO.getReferenceNo() == null || bookingDTO.getReferenceNo().isBlank() || referenceNoExistsForAnotherBooking(bookingDTO)
        ) {
            bookingDTO.setReferenceNo(nextReferenceNo(bookingDTO.getBookingDate()));
        }
    }

    private boolean referenceNoExistsForAnotherBooking(BookingDTO bookingDTO) {
        Long id = bookingDTO.getId();
        String referenceNo = bookingDTO.getReferenceNo();
        return id == null
            ? bookingRepository.existsByReferenceNo(referenceNo)
            : bookingRepository.existsByReferenceNoAndIdNot(referenceNo, id);
    }

    private boolean referenceNoExistsForAnotherBooking(String referenceNo, Long id) {
        return id == null
            ? bookingRepository.existsByReferenceNo(referenceNo)
            : bookingRepository.existsByReferenceNoAndIdNot(referenceNo, id);
    }

    private String nextReferenceNo(LocalDate bookingDate) {
        LocalDate referenceDate = bookingDate != null ? bookingDate : LocalDate.now();
        String datePart = referenceDate.format(REFERENCE_DATE_FORMAT);
        String referenceNo;

        do {
            int suffix = ThreadLocalRandom.current().nextInt(1000, 10000);
            referenceNo = "BK-" + datePart + "-" + suffix;
        } while (bookingRepository.existsByReferenceNo(referenceNo));

        return referenceNo;
    }
}
