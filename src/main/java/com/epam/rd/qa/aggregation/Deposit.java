package com.epam.rd.qa.aggregation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class Deposit {
    // TODO Place your code here
    protected final BigDecimal amount;
    private int period;

    protected Deposit(BigDecimal depositAmount, int depositPeriod){
        if (depositAmount.compareTo(BigDecimal.ZERO) <= 0 || depositPeriod <= 0 ){
            throw new IllegalArgumentException();
        }else{
            amount =  depositAmount.setScale(2, RoundingMode.HALF_UP);;
            period = depositPeriod; 
        }  
    }

    public abstract BigDecimal income();

    public BigDecimal getAmount() {
        return amount;
    }

    public int getPeriod() {
        return period;
    }

}

