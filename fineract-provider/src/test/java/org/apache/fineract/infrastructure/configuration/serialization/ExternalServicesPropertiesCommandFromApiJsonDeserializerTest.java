package org.apache.fineract.infrastructure.configuration.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalServicesPropertiesCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(ExternalServicesPropertiesCommandFromApiJsonDeserializer.class);
        assertNotNull(ExternalServicesPropertiesCommandFromApiJsonDeserializer.S3_SUPPORTED_PARAMETERS);
        assertNotNull(ExternalServicesPropertiesCommandFromApiJsonDeserializer.SMTP_SUPPORTED_PARAMETERS);
        assertNotNull(ExternalServicesPropertiesCommandFromApiJsonDeserializer.SMS_SUPPORTED_PARAMETERS);
        assertNotNull(ExternalServicesPropertiesCommandFromApiJsonDeserializer.NOTIFICATION_SUPPORTED_PARAMETERS);
    }
}