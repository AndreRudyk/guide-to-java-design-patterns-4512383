package com.example;

public class App {

    public static void main(String[] args) {
        var request = new WithdrawalRequest(20, WithdrawalRequest.Currency.USD);
        var atm = buildATM();
        atm.dispense(request);
    }

    private static ATM buildATM() {
        UsDollarATM usDollarATM = new UsDollarATM(null);
        return new EuroATM(usDollarATM);
    }

}
