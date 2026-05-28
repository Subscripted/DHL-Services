package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record DHLPOBox(
        String name1,
        String name2,
        String name3,
        int poBoxID,
        String email,
        String city,
        String country,
        String postalCode
) {}