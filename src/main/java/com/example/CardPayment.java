package com.example;

public class CardPayment implements PaymentMethod {

    @Override
    public void pay() {
        System.out.println("Payment made with card");
    }
}
