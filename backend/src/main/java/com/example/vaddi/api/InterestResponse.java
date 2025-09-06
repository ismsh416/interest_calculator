package com.example.vaddi.api;

public record InterestResponse(
        double interest,
        double total,
        double effectiveAnnualPercent
) {}
