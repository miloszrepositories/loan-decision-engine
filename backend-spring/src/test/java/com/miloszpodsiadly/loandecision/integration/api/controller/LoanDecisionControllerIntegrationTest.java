package com.miloszpodsiadly.loandecision.integration.api.controller;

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
class LoanDecisionControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnNegativeDecisionForCustomerWithDebt() throws Exception {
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
                .andExpect(jsonPath("$.reason").value("CUSTOMER_HAS_DEBT"))
                .andExpect(jsonPath("$.approvedAmount").doesNotExist())
                .andExpect(jsonPath("$.approvedPeriodMonths").doesNotExist());
    }

    @Test
    void shouldReturnFallbackOfferWhenSelectedPeriodHasNoOffer() throws Exception {
        mockMvc.perform(post("/api/v1/loan-decisions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "personalCode": "49002010976",
                                  "loanAmount": 2000,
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
    void shouldReturnOfferForSegmentTwoAtSelectedPeriod() throws Exception {
        mockMvc.perform(post("/api/v1/loan-decisions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "personalCode": "49002010987",
                                  "loanAmount": 2500,
                                  "loanPeriodMonths": 12
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.decision").value("POSITIVE"))
                .andExpect(jsonPath("$.approvedAmount").value(3600))
                .andExpect(jsonPath("$.approvedPeriodMonths").value(12));
    }

    @Test
    void shouldReturnCappedOfferForSegmentThree() throws Exception {
        mockMvc.perform(post("/api/v1/loan-decisions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "personalCode": "49002010998",
                                  "loanAmount": 5000,
                                  "loanPeriodMonths": 12
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.decision").value("POSITIVE"))
                .andExpect(jsonPath("$.approvedAmount").value(10000))
                .andExpect(jsonPath("$.approvedPeriodMonths").value(12));
    }

    @Test
    void shouldReturnNotFoundForUnknownPersonalCode() throws Exception {
        mockMvc.perform(post("/api/v1/loan-decisions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "personalCode": "49002010000",
                                  "loanAmount": 5000,
                                  "loanPeriodMonths": 24
                                }
                                """))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void shouldReturnBadRequestForInvalidRequest() throws Exception {
        mockMvc.perform(post("/api/v1/loan-decisions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "personalCode": "123",
                                  "loanAmount": 1000,
                                  "loanPeriodMonths": 10
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.details.length()").value(3));
    }
}
