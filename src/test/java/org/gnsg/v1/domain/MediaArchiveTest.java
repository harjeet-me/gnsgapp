package org.gnsg.v1.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.MediaArchiveTestSamples.*;

import org.gnsg.v1.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MediaArchiveTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MediaArchive.class);
        MediaArchive mediaArchive1 = getMediaArchiveSample1();
        MediaArchive mediaArchive2 = new MediaArchive();
        assertThat(mediaArchive1).isNotEqualTo(mediaArchive2);

        mediaArchive2.setId(mediaArchive1.getId());
        assertThat(mediaArchive1).isEqualTo(mediaArchive2);

        mediaArchive2 = getMediaArchiveSample2();
        assertThat(mediaArchive1).isNotEqualTo(mediaArchive2);
    }
}
