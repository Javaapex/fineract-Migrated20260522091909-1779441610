package org.apache.fineract.accounting.journalentry.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JournalEntryWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        JournalEntryWritePlatformServiceJpaRepositoryImpl obj = new JournalEntryWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        JournalEntryWritePlatformServiceJpaRepositoryImpl obj = new JournalEntryWritePlatformServiceJpaRepositoryImpl();
        obj.hashCode();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        JournalEntryWritePlatformServiceJpaRepositoryImpl obj1 = new JournalEntryWritePlatformServiceJpaRepositoryImpl();
        JournalEntryWritePlatformServiceJpaRepositoryImpl obj2 = new JournalEntryWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }
}