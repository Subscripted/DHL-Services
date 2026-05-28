package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Items(
        String itemDescription,
        String countryOfOrigin,
        String hscode,
        int packageQuantity,
        Amount itemValue,
        Weight itemWeight
) {}