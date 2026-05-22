package org.apache.fineract.infrastructure.campaigns.jobs.getdeliveryreportsfromsmsgateway;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GetDeliveryReportsFromSmsGatewayConfigTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        GetDeliveryReportsFromSmsGatewayConfig obj = new GetDeliveryReportsFromSmsGatewayConfig();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        GetDeliveryReportsFromSmsGatewayConfig obj = new GetDeliveryReportsFromSmsGatewayConfig();
        obj.getDeliveryReportsFromSmsGatewayJob();  // should not throw
        obj.getDeliveryReportsFromSmsGatewayTasklet();  // should not throw
    }
}