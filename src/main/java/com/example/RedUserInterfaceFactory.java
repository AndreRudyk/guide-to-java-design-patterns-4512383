package com.example;

public class RedUserInterfaceFactory implements UserInterInterfaceFactory {

    @Override
    public Button createButton() {
        return new RedButton();
    }

    @Override
    public ScrollBar createScrollBar() {
        return new RedScrollBar();
    }
}
