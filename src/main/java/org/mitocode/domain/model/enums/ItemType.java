package org.mitocode.domain.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ItemType {

    FOOD("food"),
    CLOTHING("clothing"),
    HOUSEHOLD_APPLIANCE("household_appliance"),
    FURNITURE("furniture"),
    OTHERS("others");

    private final String value;

}
