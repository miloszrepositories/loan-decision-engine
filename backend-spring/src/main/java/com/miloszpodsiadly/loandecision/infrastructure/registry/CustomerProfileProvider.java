package com.miloszpodsiadly.loandecision.infrastructure.registry;

import com.miloszpodsiadly.loandecision.domain.model.CustomerProfile;
import com.miloszpodsiadly.loandecision.domain.model.PersonalCode;

public interface CustomerProfileProvider {

    CustomerProfile getByPersonalCode(PersonalCode personalCode);
}
