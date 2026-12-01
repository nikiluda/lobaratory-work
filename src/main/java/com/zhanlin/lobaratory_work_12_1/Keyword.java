package com.zhanlin.lobaratory_work_12_1;

public class Keyword {

    private final String word;
    private final String translation;

    public Keyword(String word, String translation) {
        this.word = word;
        this.translation = translation;
    }

    public String getWord() {
        return word;
    }

    public String getTranslation() {
        return translation;
    }
}
