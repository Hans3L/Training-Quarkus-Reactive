package org.mitocode.domain.model.enums;


import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import java.util.List;

@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
public enum ShipmentStatus {
    CREATED("created", List.of("assigned")),
    ASSIGNED("assigned", List.of("picked_up")),
    PICKED_UP("picked_up", List.of("in_transit")),
    IN_TRANSIT("in_transit", List.of("at_sorting_center", "out_for_delivery")),
    DELIVERED("delivery", List.of()),
    INCIDENT("incident", List.of("in_transit", "out_for_delivery"));

    private final String state;
    private final List<String> nextStates;


    public boolean isValidNextState(String nextState) {
        return nextStates.contains(nextState);
    }

    @JsonValue
    public String getState() {
        return state;
    }


}
