package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record IdentCheck(
        String firstName,
        String lastName,
        String dateOfBirth,
        String minimumAge
) {}