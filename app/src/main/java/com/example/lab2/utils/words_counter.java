package com.example.lab2.utils;

public class words_counter {
    public int countWordsDynamic(String text) {
        int wordCount = 0;
        boolean isWord = false; // Прапорець, що показує, чи знаходимося ми всередині слова

        // Проходимо по кожному символу в рядку
        for (int i = 0; i < text.length(); i++) {
            // Перевіряємо, чи є поточний символ буквою або цифрою (тобто частиною слова)
            if (Character.isLetterOrDigit(text.charAt(i))) {
                // Якщо ми ще не всередині слова, то це початок нового слова
                if (!isWord) {
                    wordCount++;
                    isWord = true; // Встановлюємо прапорець, що ми тепер всередині слова
                }
            } else {
                // Якщо поточний символ не є буквою/цифрою (наприклад, пробіл або пунктуація),
                // це означає, що слово закінчилося.
                isWord = false; // Скидаємо прапорець
            }
        }

        return wordCount;
    }
}
