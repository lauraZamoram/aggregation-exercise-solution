package com.epam.rd.qa.aggregation;

import java.math.BigDecimal;

public abstract class Deposit {
    // TODO Place your code here
    protected final BigDecimal amount;
    protected final int period;

    protected Deposit(BigDecimal depositAmount, int depositPeriod){
        if (depositAmount.compareTo(BigDecimal.ZERO) <= 0 || depositPeriod <= 0 ){
            throw new IllegalArgumentException();
        }else{
            amount =  depositAmount;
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

