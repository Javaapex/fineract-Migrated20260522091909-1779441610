package org.apache.fineract.infrastructure.event.business.domain.share;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountCreateBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareAccountCreateBusinessEvent obj = new ShareAccountCreateBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}