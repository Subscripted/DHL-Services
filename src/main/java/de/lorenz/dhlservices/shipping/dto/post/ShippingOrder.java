package de.lorenz.dhlservices.shipping.dto.post;


import de.lorenz.dhlservices.shipping.dto.post.base.DHLShipment;
import jakarta.annotation.Nullable;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

import java.util.List;

@Builder
public record ShippingOrder(@NonNull String profile,  @NonNull List<DHLShipment> shipments, @Nullable boolean createLabel) {
}
