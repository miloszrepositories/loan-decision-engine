package com.miloszpodsiadly.loandecision.unit.infrastructure.registry;

import com.miloszpodsiadly.loandecision.domain.exception.CustomerNotFoundException;
import com.miloszpodsiadly.loandecision.domain.model.CustomerStatus;
import com.miloszpodsiadly.loandecision.domain.model.PersonalCode;
import com.miloszpodsiadly.loandecision.infrastructure.registry.MockCustomerProfileProvider;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MockCustomerProfileProviderTest {

    private final MockCustomerProfileProvider provider = new MockCustomerProfileProvider();

    @Test
    void shouldReturnKnownCustomerProfile() {
        var profile = provider.getByPersonalCode(new PersonalCode("49002010987"));

        assertThat(profile.getStatus()).isEqualTo(CustomerStatus.ACTIVE);
        assertThat(profile.getCreditModifier()).isEqualTo(300);
    }

    @Test
    void shouldThrowWhenCustomerProfileIsUnknown() {
        assertThatThrownBy(() -> provider.getByPersonalCode(new PersonalCode("49002010000")))
                .isInstanceOf(CustomerNotFoundException.class)
                .hasMessageContaining("49002010000");
    }
}
