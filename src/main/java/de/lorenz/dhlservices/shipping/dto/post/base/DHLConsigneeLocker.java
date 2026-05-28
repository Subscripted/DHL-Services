package de.lorenz.dhlservices.shipping.dto.post.base;

import lombok.NonNull;

public record DHLConsigneeLocker(
        @NonNull String name1,
        String name2,
        String name3,
        @NonNull Integer lockerID,
        @NonNull String postalCode,
        @NonNull String city,
        @NonNull String country,
        @NonNull String countryCode,
        @NonNull String contactName,
        String phone,
        String email
) implements DHLConsigneeAddress {
}
