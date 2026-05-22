package org.apache.fineract.infrastructure.campaigns.jobs.getdeliveryreportsfromsmsgateway;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GetDeliveryReportsFromSmsGatewayTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GetDeliveryReportsFromSmsGatewayTasklet obj = new GetDeliveryReportsFromSmsGatewayTasklet();
        assertNotNull(obj);
    }
}