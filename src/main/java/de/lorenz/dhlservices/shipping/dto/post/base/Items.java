package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.NonNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Items(
        @NonNull String itemDescription,
        @NonNull String countryOfOrigin,
        String hscode,
        @NonNull int packageQuantity,
        @NonNull Amount itemValue,
        @NonNull Weight itemWeight
) {
}