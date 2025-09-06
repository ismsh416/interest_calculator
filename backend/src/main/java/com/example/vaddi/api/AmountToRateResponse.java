package com.example.vaddi.api;

public record AmountToRateResponse(
        double ratePerPeriodPercent,
        double annualSimplePercent,
        double effectiveAnnualPercent
) {}
