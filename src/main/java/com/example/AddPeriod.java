package com.example;

import java.util.Objects;

public class AddPeriod implements Expression {

    private final MakeFirstLetterCapital makeFirstLetterCapital = new MakeFirstLetterCapital();


    @Override
    public String interpret(String context) {
        context = makeFirstLetterCapital.interpret(context);
        char lastCharacter = context.charAt(context.length() - 1);
        if (Objects.equals(lastCharacter, '.')) {
            return context;
        }
        return context.concat(".");
    }
}
