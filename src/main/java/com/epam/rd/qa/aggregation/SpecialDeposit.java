package com.epam.rd.qa.aggregation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SpecialDeposit extends Deposit {
    // TODO Place your code here
    protected SpecialDeposit(BigDecimal depositAmount, int depositPeriod ){
        super(depositAmount, depositPeriod);
    }

    @Override
    public BigDecimal income() {
        BigDecimal income, percentBigDecimal, actualAmounnt;
        percentBigDecimal = new BigDecimal("0.01");
        actualAmounnt = super.getAmount().setScale(2, RoundingMode.DOWN);
        for (int i = 1; i <= super.getPeriod(); i++) {
                actualAmounnt = actualAmounnt.add(percentBigDecimal.multiply(actualAmounnt).multiply(new BigDecimal(i))).setScale(2, RoundingMode.DOWN);
        }       
        income = actualAmounnt.subtract(super.getAmount()).setScale(2, RoundingMode.DOWN);

        return income.setScale(2, RoundingMode.DOWN); 
        
    }


}

    
