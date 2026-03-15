package com.miloszpodsiadly.loandecision.integration.api;

import com.miloszpodsiadly.loandecision.domain.model.CustomerProfile;
import com.miloszpodsiadly.loandecision.domain.model.CustomerStatus;
import com.miloszpodsiadly.loandecision.domain.model.PersonalCode;
import com.miloszpodsiadly.loandecision.infrastructure.registry.CustomerProfileProvider;
import com.miloszpodsiadly.loandecision.infrastructure.registry.MockCustomerProfileProvider;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Import(NoSuitableOfferIntegrationTest.TestCustomerProfileProviderConfig.class)
class NoSuitableOfferIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnNegativeDecisionWhenNoSuitableOfferExistsInAnyPeriod() throws Exception {
        mockMvc.perform(post("/api/v1/loan-decisions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "personalCode": "49002010001",
                                  "loanAmount": 2000,
                                  "loanPeriodMonths": 12
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.decision").value("NEGATIVE"))
                .andExpect(jsonPath("$.reason").value("NO_SUITABLE_OFFER_FOUND"))
                .andExpect(jsonPath("$.approvedAmount").doesNotExist())
                .andExpect(jsonPath("$.approvedPeriodMonths").doesNotExist());
    }

    @TestConfiguration
    static class TestCustomerProfileProviderConfig {

        @Bean
        @Primary
        CustomerProfileProvider customerProfileProvider(MockCustomerProfileProvider delegate) {
            return personalCode -> {
                if ("49002010001".equals(personalCode.getValue())) {
                    return new CustomerProfile(new PersonalCode("49002010001"), CustomerStatus.ACTIVE, 10);
                }
                return delegate.getByPersonalCode(personalCode);
            };
        }
    }
}
