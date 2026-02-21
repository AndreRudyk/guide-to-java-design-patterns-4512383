package com.example;

public class BankTransferPayment implements PaymentMethod {

    @Override
    public void pay() {
        System.out.println("Payment made by bank transfer");
    }
}
