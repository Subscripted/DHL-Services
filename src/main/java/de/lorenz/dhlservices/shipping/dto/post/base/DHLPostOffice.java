package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record DHLPostOffice(
        String name,
        int retailID,
        String postNumber,
        String email,
        String city,
        String country,
        String postalCode
) {}