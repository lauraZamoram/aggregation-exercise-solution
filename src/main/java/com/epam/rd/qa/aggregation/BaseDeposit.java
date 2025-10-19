package com.epam.rd.qa.aggregation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BaseDeposit extends Deposit{

    protected BaseDeposit(BigDecimal depositAmount, int depositPeriod) {
        super(depositAmount, depositPeriod);        
    }

    @Override
    public BigDecimal income() {
        BigDecimal income, percentBigDecimal, actualAmounnt;
        percentBigDecimal = new BigDecimal("0.05");
        actualAmounnt = super.getAmount().setScale(2, RoundingMode.DOWN);
        for (int i = 0; i < super.getPeriod(); i++) {
                actualAmounnt = actualAmounnt.add(percentBigDecimal.multiply(actualAmounnt)).setScale(2, RoundingMode.DOWN);
        }       
        income = actualAmounnt.subtract(super.getAmount()).setScale(2, RoundingMode.DOWN);

        return income.setScale(2, RoundingMode.DOWN); 
        
    }
    
    
}
