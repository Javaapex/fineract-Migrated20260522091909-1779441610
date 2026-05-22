package org.apache.fineract.infrastructure.event.external.service.serialization.serializer.share;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareProductDividentsCreateBusinessEventSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ShareProductDividentsCreateBusinessEventSerializer obj = new ShareProductDividentsCreateBusinessEventSerializer();
        assertNotNull(obj);
    }
}