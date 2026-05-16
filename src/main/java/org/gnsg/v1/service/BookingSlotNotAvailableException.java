package org.gnsg.v1.service;

import org.gnsg.v1.web.rest.errors.BadRequestAlertException;

public class BookingSlotNotAvailableException extends BadRequestAlertException {

    private static final String ENTITY_NAME = "booking";

    public BookingSlotNotAvailableException() {
        super("Booking slot is not available", ENTITY_NAME, "slotnotavailable");
    }
}
