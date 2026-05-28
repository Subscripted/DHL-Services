package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.NonNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record DHLConsignee(
        @NonNull String name1,
        String name2,
        String name3,
        String dispatchingInformation,
        @NonNull String addressStreet,
        @NonNull String addressHouse,
        String additionalAddressInformation1,
        String additionalAddressInformation2,
        @NonNull String postalCode,
        @NonNull String city,
        String state,
        @NonNull String country,
        @NonNull String countryCode,
        @NonNull String contactName,
        String phone,
        String email
) implements DHLConsigneeAddress {
}