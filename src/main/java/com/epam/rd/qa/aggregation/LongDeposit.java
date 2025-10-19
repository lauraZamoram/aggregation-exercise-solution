package com.epam.rd.qa.aggregation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class LongDeposit extends Deposit {
    // TODO Place your code here
    public LongDeposit(BigDecimal depositAmount, int depositPeriod) {
        super(depositAmount, depositPeriod);
    }

    @Override
    public BigDecimal income() {
        BigDecimal income, percentBigDecimal, actualAmounnt;
        percentBigDecimal = new BigDecimal(0.15);
        actualAmounnt = super.getAmount();

        if (super.getPeriod() <= 6) {
            income = new BigDecimal(0);
        } else {
            for (int i = 0; i < (super.getPeriod()-6) ; i++) {
                actualAmounnt = actualAmounnt.add(percentBigDecimal.multiply(actualAmounnt));
            }
            income = actualAmounnt.subtract(super.getAmount()).setScale(2, RoundingMode.HALF_UP);
        }
        return income;
    }

}
