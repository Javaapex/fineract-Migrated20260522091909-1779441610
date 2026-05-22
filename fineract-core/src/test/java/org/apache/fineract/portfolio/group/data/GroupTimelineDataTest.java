package org.apache.fineract.portfolio.group.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupTimelineDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GroupTimelineData obj = new GroupTimelineData(null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.hashCode();
    }
}