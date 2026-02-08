package com.example;

public class App {

    public static void main(String[] args) {
        var englishLocalizedMessage = new EnglishLocalizedMessage();
        var englishGreeting = new Greeting(englishLocalizedMessage);
        englishGreeting.print();

        var frenchMessageAdapter = new FrenchLocalizedMessageAdapter();
        var frenchGreeting = new Greeting(frenchMessageAdapter);
        frenchGreeting.print();
    }

}
