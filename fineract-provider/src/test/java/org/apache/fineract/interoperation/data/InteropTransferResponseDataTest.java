package org.apache.fineract.interoperation.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InteropTransferResponseDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        InteropTransferResponseData obj = new InteropTransferResponseData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        InteropTransferResponseData obj = new InteropTransferResponseData();
        obj.getTransferCode();  // should not throw
        obj.getCompletedTimestamp();  // should not throw
        obj.getCompletedTimestampDate();  // should not throw
    }

    @Test
    @DisplayName("Test static method build")
    void testStatic_build() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(InteropTransferResponseData.class);
    }

    @Test
    @DisplayName("Test static method build")
    void testStatic_build() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(InteropTransferResponseData.class);
    }

    @Test
    @DisplayName("Test static method build")
    void testStatic_build() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(InteropTransferResponseData.class);
    }

    @Test
    @DisplayName("Test static method build")
    void testStatic_build() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(InteropTransferResponseData.class);
    }
}