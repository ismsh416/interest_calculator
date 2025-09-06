package com.example.vaddi.service;

import org.springframework.stereotype.Service;
import com.example.vaddi.api.Enums;

@Service
public class VaddiService {

    private int periodsPerYear(Enums.PeriodUnit unit) {
        return switch (unit) {
            case DAY -> 365;
            case MONTH -> 12;
            case YEAR -> 1;
        };
    }

    private int n(Enums.Compounding c) {
        if (c == null) return 12;
        return switch (c) {
            case DAILY -> 365;
            case MONTHLY -> 12;
            case YEARLY -> 1;
        };
    }

    public static class AmountToRate {
        public final double ratePerPeriodPct;
        public final double annualSimplePct;
        public final double effectiveAnnualPct;
        public AmountToRate(double a, double b, double c) { ratePerPeriodPct=a; annualSimplePct=b; effectiveAnnualPct=c; }
    }

    public AmountToRate amountToRate(double amountPerLakh, Enums.PeriodUnit unit, Enums.Compounding comp) {
        int ppy = periodsPerYear(unit);
        double ratePerPeriod = amountPerLakh / 100000.0; // decimal
        double ratePerPeriodPct = ratePerPeriod * 100.0;
        double annualSimple = ratePerPeriodPct * ppy;
        int compN = (comp == null) ? ppy : n(comp);
        double effectiveAnnual = (Math.pow(1 + ratePerPeriod, compN) - 1) * 100.0;
        return new AmountToRate(ratePerPeriodPct, annualSimple, effectiveAnnual);
    }

    public double rateToAmount(double annualRatePct, Enums.PeriodUnit unit) {
        int ppy = periodsPerYear(unit);
        double ratePerPeriodPct = annualRatePct / ppy;
        return 100000.0 * (ratePerPeriodPct / 100.0);
    }

    public static class InterestOut {
        public final double interest;
        public final double total;
        public final double effAnnualPct;
        public InterestOut(double i, double t, double e) { interest=i; total=t; effAnnualPct=e; }
    }

    public InterestOut interest(double principal, double annualRatePct, int months, Enums.Mode mode, Enums.Compounding comp) {
        double years = months / 12.0;
        double rAnnual = annualRatePct / 100.0;
        if (mode == Enums.Mode.SIMPLE) {
            double interest = principal * rAnnual * years;
            return new InterestOut(interest, principal + interest, annualRatePct);
        } else {
            int compN = n(comp == null ? Enums.Compounding.MONTHLY : comp);
            double factor = Math.pow(1 + rAnnual / compN, compN * years);
            double total = principal * factor;
            return new InterestOut(total - principal, total, (factor - 1) * 100.0);
        }
    }
}
