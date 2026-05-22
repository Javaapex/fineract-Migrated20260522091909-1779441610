package org.apache.fineract.spm.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ScorecardTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        Scorecard obj = new Scorecard();
        assertNotNull(obj);
        obj.setSurvey(null);
        assertEquals(null, obj.getSurvey());
        obj.setQuestion(null);
        assertEquals(null, obj.getQuestion());
        obj.setResponse(null);
        assertEquals(null, obj.getResponse());
        obj.setAppUser(null);
        assertEquals(null, obj.getAppUser());
        obj.setClient(null);
        assertEquals(null, obj.getClient());
        obj.setCreatedOn(null);
        assertEquals(null, obj.getCreatedOn());
        obj.setValue(1);
        assertEquals(1, obj.getValue());
    }
}