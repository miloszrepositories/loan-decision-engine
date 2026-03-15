package com.miloszpodsiadly.loandecision.integration.api;

import com.miloszpodsiadly.loandecision.BackendSpringApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = BackendSpringApplication.class)
@AutoConfigureMockMvc
@Import(GlobalExceptionHandlerIntegrationTest.TestErrorController.class)
class GlobalExceptionHandlerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnStructuredNotFoundError() throws Exception {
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
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").value("Customer profile not found for personal code: 49002010000"))
                .andExpect(jsonPath("$.details[0]").value("Customer profile not found for personal code: 49002010000"));
    }

    @Test
    void shouldReturnStructuredValidationError() throws Exception {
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
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value("Validation failed"));
    }

    @Test
    void shouldReturnStructuredGenericServerError() throws Exception {
        mockMvc.perform(get("/api/test/runtime-error")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(500))
                .andExpect(jsonPath("$.error").value("Internal Server Error"))
                .andExpect(jsonPath("$.message").value("Unexpected server error"))
                .andExpect(jsonPath("$.details[0]").value("Boom"));
    }

    @RestController
    static class TestErrorController {

        @GetMapping("/api/test/runtime-error")
        void throwRuntimeException() {
            throw new RuntimeException("Boom");
        }
    }
}
