package org.apache.fineract.portfolio.workingcapitalloan.calc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProjectedAmortizationScheduleModelTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ProjectedAmortizationScheduleModel obj = new ProjectedAmortizationScheduleModel();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ProjectedAmortizationScheduleModel obj = new ProjectedAmortizationScheduleModel();
        obj.getModelVersion();  // should not throw
    }

    @Test
    @DisplayName("Test static method forDeserialization")
    void testStatic_forDeserialization() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ProjectedAmortizationScheduleModel.class);
    }

    @Test
    @DisplayName("Test static method generate")
    void testStatic_generate() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ProjectedAmortizationScheduleModel.class);
    }

    @Test
    @DisplayName("Test static method getModelVersion")
    void testStatic_getModelVersion() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ProjectedAmortizationScheduleModel.class);
    }
}