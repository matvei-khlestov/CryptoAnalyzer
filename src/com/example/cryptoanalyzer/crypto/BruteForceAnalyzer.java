package com.example.cryptoanalyzer.crypto;

import com.example.cryptoanalyzer.cipher.Alphabet;
import com.example.cryptoanalyzer.cipher.CaesarCipher;

public class BruteForceAnalyzer {

    private final CaesarCipher cipher = new CaesarCipher();
    private final Alphabet alphabet = new Alphabet();

    public String decrypt(String encryptedText) {

        String bestResult = "";
        int bestScore = -1;

        for (int key = 0; key < alphabet.length(); key++) {

            String decrypted = cipher.decrypt(encryptedText, key);

            int score = calculateScore(decrypted);

            if (score > bestScore) {
                bestScore = score;
                bestResult = decrypted;
            }
        }

        return bestResult;
    }

    private int calculateScore(String text) {

        int score = 0;

        String lower = text.toLowerCase();

        String[] words = {
                " и ",
                " в ",
                " не ",
                " на ",
                " что ",
                " это ",
                " как ",
                " с ",
                " по "
        };

        for (String word : words) {
            if (lower.contains(word)) {
                score += 10;
            }
        }

        if (lower.contains(". ")) score += 5;
        if (lower.contains(", ")) score += 5;
        if (lower.contains("! ")) score += 5;
        if (lower.contains("? ")) score += 5;

        return score;
    }
}