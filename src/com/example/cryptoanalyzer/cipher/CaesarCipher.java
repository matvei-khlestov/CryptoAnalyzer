package com.example.cryptoanalyzer.cipher;

public class CaesarCipher {

    private final Alphabet alphabet = new Alphabet();

    public String encrypt(String text, int key) {
        return process(text, key);
    }

    public String decrypt(String text, int key) {
        return process(text, -key);
    }

    private String process(String text, int key) {

        StringBuilder result = new StringBuilder();

        int alphabetLength = alphabet.length();

        for (char symbol : text.toCharArray()) {

            if (!alphabet.contains(symbol)) {
                result.append(symbol);
                continue;
            }

            int index = alphabet.indexOf(symbol);

            int newIndex = (index + key) % alphabetLength;

            if (newIndex < 0) {
                newIndex += alphabetLength;
            }

            result.append(alphabet.getChar(newIndex));
        }

        return result.toString();
    }
}