package com.miloszpodsiadly.loandecision.integration.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class LoanDecisionFlowIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnSelectedPeriodOfferForSegmentOneWhenTwentyFourMonthsIsValid() throws Exception {
        mockMvc.perform(post("/api/v1/loan-decisions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "personalCode": "49002010976",
                                  "loanAmount": 10000,
                                  "loanPeriodMonths": 24
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.decision").value("POSITIVE"))
                .andExpect(jsonPath("$.approvedAmount").value(2400))
                .andExpect(jsonPath("$.approvedPeriodMonths").value(24))
                .andExpect(jsonPath("$.reason").value("APPROVED"));
    }

    @Test
    void shouldFallbackToSixtyMonthsForSegmentOneWhenTwelveMonthsIsInvalid() throws Exception {
        mockMvc.perform(post("/api/v1/loan-decisions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "personalCode": "49002010976",
                                  "loanAmount": 10000,
                                  "loanPeriodMonths": 12
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.decision").value("POSITIVE"))
                .andExpect(jsonPath("$.approvedAmount").value(6000))
                .andExpect(jsonPath("$.approvedPeriodMonths").value(60))
                .andExpect(jsonPath("$.reason").value("APPROVED"));
    }

    @Test
    void shouldReturnCappedOfferForSegmentThreeAtSixtyMonths() throws Exception {
        mockMvc.perform(post("/api/v1/loan-decisions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "personalCode": "49002010998",
                                  "loanAmount": 9000,
                                  "loanPeriodMonths": 60
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.decision").value("POSITIVE"))
                .andExpect(jsonPath("$.approvedAmount").value(10000))
                .andExpect(jsonPath("$.approvedPeriodMonths").value(60))
                .andExpect(jsonPath("$.reason").value("APPROVED"));
    }

    @Test
    void shouldReturnCappedOfferForSegmentTwoAtFiftyFourMonths() throws Exception {
        mockMvc.perform(post("/api/v1/loan-decisions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "personalCode": "49002010987",
                                  "loanAmount": 4000,
                                  "loanPeriodMonths": 54
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.decision").value("POSITIVE"))
                .andExpect(jsonPath("$.approvedAmount").value(10000))
                .andExpect(jsonPath("$.approvedPeriodMonths").value(54))
                .andExpect(jsonPath("$.reason").value("APPROVED"));
    }

    @Test
    void shouldReturnNegativeDecisionForDebtCustomer() throws Exception {
        mockMvc.perform(post("/api/v1/loan-decisions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "personalCode": "49002010965",
                                  "loanAmount": 5000,
                                  "loanPeriodMonths": 24
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.decision").value("NEGATIVE"))
                .andExpect(jsonPath("$.reason").value("CUSTOMER_HAS_DEBT"));
    }
}
