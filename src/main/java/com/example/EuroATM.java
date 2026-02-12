package com.example;

public class EuroATM extends ATM {

    public EuroATM(ATM nextAtm) {
        super(nextAtm);
    }

    @Override
    public void dispense(WithdrawalRequest request) {
        if (WithdrawalRequest.Currency.EUR == request.getCurrency()) {
            System.out.println("Dispensing €" + request.getAmount());
        } else if (nextAtm != null) {
            nextAtm.dispense(request);
        }
    }
}
