package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.NonNull;

import java.util.List;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DHLCustoms(
        @NonNull String invoiceNo,
        String exportType,
        String exportDescription,
        String shippingConditions,
        String permitNo,
        String attestationNo,
        boolean hasElectronicExportNotification,
        String MRN,
        PostalCharges postalCharges,
        String officeOfOrigin,
        String shipperCustomsRef,
        String consigneeCustomsRef,
        @NonNull List<Items> item
) {
}