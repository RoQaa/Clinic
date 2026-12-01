package com.medicine.clinic_api.billing;

import java.math.BigDecimal;
import java.util.List;

public class BillingDemo {
    public static void main(String[] args) {
        List<FeeCalculator> list = List.of(new CashFeeCalculator(), new InsuranceFeeCalculator(new BigDecimal("0.8")));
        list.forEach(item -> System.out.println(item.patientPays(new BigDecimal("500"))));
    }
}
