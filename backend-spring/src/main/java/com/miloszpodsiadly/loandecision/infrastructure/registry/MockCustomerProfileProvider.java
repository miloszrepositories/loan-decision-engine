package com.miloszpodsiadly.loandecision.infrastructure.registry;

import com.miloszpodsiadly.loandecision.domain.exception.CustomerNotFoundException;
import com.miloszpodsiadly.loandecision.domain.model.CustomerProfile;
import com.miloszpodsiadly.loandecision.domain.model.CustomerStatus;
import com.miloszpodsiadly.loandecision.domain.model.PersonalCode;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class MockCustomerProfileProvider implements CustomerProfileProvider {

    private static final Map<String, CustomerProfile> PROFILES = Map.of(
            "49002010965", new CustomerProfile(new PersonalCode("49002010965"), CustomerStatus.DEBT, null),
            "49002010976", new CustomerProfile(new PersonalCode("49002010976"), CustomerStatus.ACTIVE, 100),
            "49002010987", new CustomerProfile(new PersonalCode("49002010987"), CustomerStatus.ACTIVE, 300),
            "49002010998", new CustomerProfile(new PersonalCode("49002010998"), CustomerStatus.ACTIVE, 1000)
    );

    @Override
    public CustomerProfile getByPersonalCode(PersonalCode personalCode) {
        CustomerProfile customerProfile = PROFILES.get(personalCode.getValue());
        if (customerProfile == null) {
            throw new CustomerNotFoundException("Customer profile not found for personal code: " + personalCode.getValue());
        }
        return customerProfile;
    }
}
