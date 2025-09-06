package com.example.vaddi.api;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.NotNull;

public record InterestRequest(
        @Positive double principal,
        @Positive double annualRatePercent,
        @Positive int months,
        @NotNull Enums.Mode mode,
        Enums.Compounding compounding
) {}
