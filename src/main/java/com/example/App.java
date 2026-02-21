package com.example;

public class App {

    public static void main(String[] args) {

        var checkoutPage = new CheckoutPage();

        checkoutPage.pay(new CardPayment());
        checkoutPage.pay(new BankTransferPayment());

    }

}
