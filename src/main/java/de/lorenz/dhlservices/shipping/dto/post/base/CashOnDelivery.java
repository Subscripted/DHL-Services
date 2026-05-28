package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.NonNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CashOnDelivery(
        @NonNull Amount amount,
        @NonNull  BankAccount bankAccount,
        @NonNull  String accountReference,
        @NonNull  String transferNote1,
        String transferNote2
) {}