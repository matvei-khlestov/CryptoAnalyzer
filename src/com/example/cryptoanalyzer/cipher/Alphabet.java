package com.example.cryptoanalyzer.cipher;

public class Alphabet {

    public static final String ALPHABET =
            "абвгдеёжзийклмнопрстуфхцчшщъыьэюя" +
                    ".,\":-!? ";

    public int length() {
        return ALPHABET.length();
    }

    public int indexOf(char symbol) {
        return ALPHABET.indexOf(symbol);
    }

    public char getChar(int index) {
        return ALPHABET.charAt(index);
    }

    public boolean contains(char symbol) {
        return ALPHABET.indexOf(symbol) != -1;
    }
}