package org.apache.fineract.infrastructure.event.business.domain.share;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountApproveBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareAccountApproveBusinessEvent obj = new ShareAccountApproveBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}