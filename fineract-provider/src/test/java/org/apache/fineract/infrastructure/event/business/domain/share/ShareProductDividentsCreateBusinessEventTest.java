package org.apache.fineract.infrastructure.event.business.domain.share;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductDividentsCreateBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareProductDividentsCreateBusinessEvent obj = new ShareProductDividentsCreateBusinessEvent(1L);
        assertNotNull(obj);
        obj.getType();
        obj.getCategory();
        obj.getAggregateRootId();
    }
}