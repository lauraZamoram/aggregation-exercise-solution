package com.epam.rd.qa.aggregation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class LongDeposit extends Deposit {
    // TODO Place your code here
    protected LongDeposit(BigDecimal depositAmount, int depositPeriod) {
        super(depositAmount, depositPeriod);
    }

    @Override
    public BigDecimal income() {
        BigDecimal income, percentBigDecimal, actualAmounnt;
        percentBigDecimal = new BigDecimal("0.15");
        actualAmounnt = super.getAmount().setScale(2, RoundingMode.DOWN);

        if (super.getPeriod() <= 6) {
            income = new BigDecimal(0).setScale(2, RoundingMode.DOWN);;
        } else {
            for (int i = 0; i < (super.getPeriod()-6) ; i++) {
                actualAmounnt = actualAmounnt.add(percentBigDecimal.multiply(actualAmounnt)).setScale(2,RoundingMode.DOWN);
            }
            income = actualAmounnt.subtract(super.getAmount()).setScale(2, RoundingMode.DOWN);
        }
        return income.setScale(2, RoundingMode.DOWN);
    }

}
