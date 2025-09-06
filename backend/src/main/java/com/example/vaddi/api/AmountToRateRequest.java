package com.example.vaddi.api;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.NotNull;

public record AmountToRateRequest(

        @Positive double amountPerLakh,
        @NotNull Enums.PeriodUnit periodUnit,
        Enums.Compounding compounding
) {}
