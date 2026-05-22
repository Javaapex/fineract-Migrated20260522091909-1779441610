package org.apache.fineract.infrastructure.contentstore.policy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DefaultDeleteContentPolicyTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DefaultDeleteContentPolicy obj = new DefaultDeleteContentPolicy();
        assertNotNull(obj);
    }
}