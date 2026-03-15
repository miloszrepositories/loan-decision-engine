package com.miloszpodsiadly.loandecision.integration.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityConfigIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldAllowCorsPreflightForFrontendOrigin() throws Exception {
        mockMvc.perform(options("/api/v1/loan-decisions")
                        .header("Origin", "http://localhost:5173")
                        .header("Access-Control-Request-Method", "POST"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:5173"));
    }

    @Test
    void shouldDenyUnexpectedRoutes() throws Exception {
        mockMvc.perform(get("/internal-only"))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldExposeSecurityHeadersForApiResponse() throws Exception {
        mockMvc.perform(post("/api/v1/loan-decisions")
                        .contentType("application/json")
                        .content("""
                                {
                                  "personalCode": "49002010987",
                                  "loanAmount": 5000,
                                  "loanPeriodMonths": 24
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(header().string("X-Content-Type-Options", "nosniff"))
                .andExpect(header().string("X-Frame-Options", "SAMEORIGIN"))
                .andExpect(header().string("Referrer-Policy", "no-referrer"));
    }
}
