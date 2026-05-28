package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;


@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ReturnAddress(
        String name1,
        String name2,
        String name3,
        String dispatchingInformation,
        String addressStreet,
        String addressHouse,
        String additionalAddressInformation1,
        String additionalAddressInformation2,
        String postalCode,
        String city,
        String state,
        String country,
        String contactName,
        String phone,
        String email
) {}