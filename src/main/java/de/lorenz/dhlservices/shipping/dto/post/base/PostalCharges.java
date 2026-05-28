package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PostalCharges(
        String currency,
        int value
) {}