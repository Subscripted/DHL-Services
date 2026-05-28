package de.lorenz.dhlservices.shipping.dto.post.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.NonNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BankAccount(
        @NonNull String accountHolder,
        @NonNull String bankName,
        @NonNull String iban,
        @NonNull String bic
) {}