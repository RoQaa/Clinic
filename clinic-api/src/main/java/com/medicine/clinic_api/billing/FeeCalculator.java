package com.medicine.clinic_api.billing;

import java.math.BigDecimal;

public interface FeeCalculator {
    BigDecimal patientPays(BigDecimal visitFee);
}
