package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import de.lorenz.dhlservices.shipping.ParcelTyp;
import lombok.Builder;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DHLShipment(
        ParcelTyp product,
        String billingNumber,
        String refNo,
        String costCenter,
        String creationSoftware,
        String shipDate,
        DHLShipper shipper,
        DHLConsignee consignee,
        DHLDetails details,
        DHLServices services,
        DHLCustoms customs
) {}