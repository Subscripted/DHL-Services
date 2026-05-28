package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record DHLRetoure(
        String billingNumber,
        String refNo,
        ReturnAddress returnAddress,
        boolean goGreenPlus
) {}