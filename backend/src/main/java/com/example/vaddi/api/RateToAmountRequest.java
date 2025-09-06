package com.example.vaddi.api;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.NotNull;

public record RateToAmountRequest(
        @Positive double annualRatePercent,
        @NotNull Enums.PeriodUnit periodUnit
) {}
