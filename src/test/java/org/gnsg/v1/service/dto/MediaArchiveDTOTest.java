package org.gnsg.v1.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MediaArchiveDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MediaArchiveDTO.class);
        MediaArchiveDTO mediaArchiveDTO1 = new MediaArchiveDTO();
        mediaArchiveDTO1.setId(1L);
        MediaArchiveDTO mediaArchiveDTO2 = new MediaArchiveDTO();
        assertThat(mediaArchiveDTO1).isNotEqualTo(mediaArchiveDTO2);
        mediaArchiveDTO2.setId(mediaArchiveDTO1.getId());
        assertThat(mediaArchiveDTO1).isEqualTo(mediaArchiveDTO2);
        mediaArchiveDTO2.setId(2L);
        assertThat(mediaArchiveDTO1).isNotEqualTo(mediaArchiveDTO2);
        mediaArchiveDTO1.setId(null);
        assertThat(mediaArchiveDTO1).isNotEqualTo(mediaArchiveDTO2);
    }
}
