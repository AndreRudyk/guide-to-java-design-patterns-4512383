package com.example;

public class UsDollarATM extends ATM {

    public UsDollarATM(ATM nextAtm) {
        super(nextAtm);
    }

    @Override
    public void dispense(WithdrawalRequest request) {
        if (WithdrawalRequest.Currency.USD == request.getCurrency()) {
            System.out.println("Dispensing $" + request.getAmount());
        } else if (nextAtm != null) {
            nextAtm.dispense(request);
        }
    }


}
