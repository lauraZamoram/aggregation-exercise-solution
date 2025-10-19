package com.epam.rd.qa.aggregation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Client {

    private Deposit[] deposits;

    public Client() {
        // TODO Replace throw with your code
        deposits = new Deposit[10];
    }

    public boolean addDeposit(Deposit deposit) {
        // TODO Replace throw with your code
        for (int i = 0; i < deposits.length; i++) {
            if (deposits[i] == null) {
                deposits[i] = deposit;
                return true;
            }
        }
        return false;
    }

    public BigDecimal totalIncome() {
        // TODO Replace throw with your code
        BigDecimal total = new BigDecimal("0.00");
        for (Deposit deposit : deposits) {
            if (deposit != null) {
                total = total.add(deposit.income());
            }
        }
        return total.setScale(2, RoundingMode.HALF_EVEN);
    }

    public BigDecimal maxIncome() {
        // TODO Replace throw with your code
        BigDecimal maxIncome = new BigDecimal("0.00");
        for (Deposit deposit : deposits) {
            if (deposit != null) {
                BigDecimal income = deposit.income();
                if (income.compareTo(maxIncome) > 0) {
                    maxIncome = income;
                }
            }
        }

        return maxIncome.setScale(2, RoundingMode.HALF_EVEN);
    }

    public BigDecimal getIncomeByNumber(int number) {
        // TODO Replace throw with your code
        if(deposits[number] == null || number < 0 || number >= deposits.length){
            return new BigDecimal("0.00");
        }else{
            return deposits[number].income();
        }
        
    }
}
