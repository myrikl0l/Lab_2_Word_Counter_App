package com.example.lab2.utils;

public class sentences_counter {

    public int countSentencesDynamic(String text) {
        String[] sentences = text.split("[.!?]+");
        return sentences.length;
    }
}
