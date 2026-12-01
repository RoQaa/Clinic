package com.medicine.clinic_api.billing;

import java.math.BigDecimal;

public class CashFeeCalculator implements  FeeCalculator{
    @Override
    public BigDecimal patientPays(BigDecimal visitFee) {
        return visitFee;
    }
}
