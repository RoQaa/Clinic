package com.medicine.clinic_api.billing;

import java.math.BigDecimal;

public class InsuranceFeeCalculator implements FeeCalculator {
    private final BigDecimal coverage;   // e.g. 0.8 = insurance pays 80%

    public InsuranceFeeCalculator(BigDecimal coverage) {

        if (coverage.compareTo(BigDecimal.ZERO) < 0 || coverage.compareTo(BigDecimal.ONE) > 0)
            throw new IllegalArgumentException("coverage cannot be less than zero or bigger than one");
        this.coverage = coverage;
    }

    @Override
    public BigDecimal patientPays(BigDecimal visitFee) {
        return visitFee.multiply(BigDecimal.ONE.subtract(coverage));
    }
}
