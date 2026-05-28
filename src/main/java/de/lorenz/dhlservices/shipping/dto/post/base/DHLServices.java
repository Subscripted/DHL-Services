package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DHLServices(
        String preferredNeighbour,
        String preferredLocation,
        String visualCheckOfAge,
        boolean namedPersonOnly,
        IdentCheck identCheck,
        boolean signedForByRecipient,
        String endorsement,
        String preferredDay,
        boolean noNeighbourDelivery,
        AdditionalInsurance additionalInsurance,
        boolean bulkyGoods,
        CashOnDelivery cashOnDelivery,
        String individualSenderRequirement,
        boolean premium,
        boolean closestDropPoint,
        String parcelOutletRouting,
        boolean goGreenPlus,
        DHLRetoure dhlRetoure,
        boolean postalDeliveryDutyPaid
) {}