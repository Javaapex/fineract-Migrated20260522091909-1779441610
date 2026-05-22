package org.apache.fineract.infrastructure.configuration.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalServicesPropertiesRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ExternalServicesPropertiesRepositoryWrapper obj = new ExternalServicesPropertiesRepositoryWrapper(null);
        assertNotNull(obj);
    }
}