package com.typeMe.typerPackage.Languages;

public enum Language {

    ENGLISH("english"),
    HINDI("hindi"),
    ASSAMESE("assamese");


    private String title;
    Language(String title) {
        this.title = title;
    }
    public String getTitle() {
        return title;
    }
}
