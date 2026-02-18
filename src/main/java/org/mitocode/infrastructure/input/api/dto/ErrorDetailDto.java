package org.mitocode.infrastructure.input.api.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record ErrorDetailDto(String campo, String error) {}

