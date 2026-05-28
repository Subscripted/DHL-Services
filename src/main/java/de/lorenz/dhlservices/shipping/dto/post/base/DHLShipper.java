package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.NonNull;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DHLShipper(
        @NonNull String name1,
        String name2,
        String name3,
        @NonNull String addressStreet,
        @NonNull String addressHouse,
        @NonNull String postalCode,
        @NonNull String city,
        @NonNull String country,
        String contactName,
        String email,
        @NonNull DHLShipperReference shipperReference
) {
}