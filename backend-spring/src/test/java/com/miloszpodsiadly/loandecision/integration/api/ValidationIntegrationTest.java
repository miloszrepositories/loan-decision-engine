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
class ValidationIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnReadableValidationDetailsForInvalidValues() throws Exception {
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
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.details[0]").exists())
                .andExpect(jsonPath("$.details[1]").exists())
                .andExpect(jsonPath("$.details[2]").exists());
    }

    @Test
    void shouldReturnRequiredFieldMessagesForMissingValues() throws Exception {
        mockMvc.perform(post("/api/v1/loan-decisions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "personalCode": "",
                                  "loanAmount": null,
                                  "loanPeriodMonths": null
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details.length()").value(4))
                .andExpect(jsonPath("$.details[*]").value(org.hamcrest.Matchers.hasItem("personalCode: personalCode is required")))
                .andExpect(jsonPath("$.details[*]").value(org.hamcrest.Matchers.hasItem("personalCode: personalCode must contain exactly 11 digits")))
                .andExpect(jsonPath("$.details[*]").value(org.hamcrest.Matchers.hasItem("loanAmount: loanAmount is required")))
                .andExpect(jsonPath("$.details[*]").value(org.hamcrest.Matchers.hasItem("loanPeriodMonths: loanPeriodMonths is required")));
    }
}
