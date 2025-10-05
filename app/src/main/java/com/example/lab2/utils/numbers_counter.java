package com.example.lab2.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class numbers_counter {

    public int countNumbersDynamic(String text) {
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(text);

        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }
}
