package com.example.vaddi.api;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.vaddi.service.VaddiService;

@RestController
@RequestMapping("/api/v1")
@Validated
@CrossOrigin(origins = "*")
public class VaddiController {
    private final VaddiService service;

    public VaddiController(VaddiService service) {
        this.service = service;
    }

    @PostMapping("/convert/amount-to-rate")
    public ResponseEntity<AmountToRateResponse> amountToRate(@RequestBody AmountToRateRequest req) {
        var out = service.amountToRate(req.amountPerLakh(), req.periodUnit(), req.compounding());
        return ResponseEntity.ok(new AmountToRateResponse(out.ratePerPeriodPct, out.annualSimplePct, out.effectiveAnnualPct));
    }

    @PostMapping("/convert/rate-to-amount")
    public ResponseEntity<RateToAmountResponse> rateToAmount(@RequestBody RateToAmountRequest req) {
        double apl = service.rateToAmount(req.annualRatePercent(), req.periodUnit());
        return ResponseEntity.ok(new RateToAmountResponse(apl));
    }

    @PostMapping("/calc/interest")
    public ResponseEntity<InterestResponse> interest(@RequestBody InterestRequest req) {
        var out = service.interest(req.principal(), req.annualRatePercent(), req.months(), req.mode(), req.compounding());
        return ResponseEntity.ok(new InterestResponse(out.interest, out.total, out.effAnnualPct));
    }
}
