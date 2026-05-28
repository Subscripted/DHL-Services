package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record DHLLocker(
        String name,
        int lockerID,
        String postNumber,
        String city,
        String country,
        String postalCode
) {}