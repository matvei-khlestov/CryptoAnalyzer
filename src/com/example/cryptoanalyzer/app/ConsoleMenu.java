package com.example.cryptoanalyzer.app;

import com.example.cryptoanalyzer.cipher.CaesarCipher;
import com.example.cryptoanalyzer.crypto.BruteForceAnalyzer;
import com.example.cryptoanalyzer.file.FileService;
import com.example.cryptoanalyzer.model.OperationMode;

import java.util.Scanner;

public class ConsoleMenu {

    private final Scanner scanner = new Scanner(System.in);

    private final FileService fileService = new FileService();
    private final CaesarCipher cipher = new CaesarCipher();
    private final BruteForceAnalyzer bruteForce = new BruteForceAnalyzer();

    public void start() {

        while (true) {

            printMenu();

            int choice = Integer.parseInt(scanner.nextLine());

            OperationMode mode;

            switch (choice) {
                case 1:
                    mode = OperationMode.ENCRYPT;
                    break;
                case 2:
                    mode = OperationMode.DECRYPT;
                    break;
                case 3:
                    mode = OperationMode.BRUTE_FORCE;
                    break;
                case 0:
                    mode = OperationMode.EXIT;
                    break;
                default:
                    System.out.println("Неверный выбор.");
                    continue;
            }

            if (mode == OperationMode.EXIT) {
                System.out.println("До свидания!");
                return;
            }

            process(mode);
        }
    }

    private void printMenu() {

        System.out.println();
        System.out.println("===== Crypto Analyzer =====");
        System.out.println("1. Шифрование");
        System.out.println("2. Расшифровка");
        System.out.println("3. Brute Force");
        System.out.println("0. Выход");
        System.out.print("Выберите пункт: ");
    }

    private void process(OperationMode mode) {

        System.out.print("Введите путь к исходному файлу: ");
        String input = scanner.nextLine();

        System.out.print("Введите путь к новому файлу: ");
        String output = scanner.nextLine();

        String text = fileService.readFile(input);

        String result = "";

        switch (mode) {

            case ENCRYPT:

                System.out.print("Введите ключ: ");
                int encryptKey = Integer.parseInt(scanner.nextLine());

                result = cipher.encrypt(text, encryptKey);
                break;

            case DECRYPT:

                System.out.print("Введите ключ: ");
                int decryptKey = Integer.parseInt(scanner.nextLine());

                result = cipher.decrypt(text, decryptKey);
                break;

            case BRUTE_FORCE:

                result = bruteForce.decrypt(text);
                break;
        }

        fileService.writeFile(output, result);

        System.out.println("Готово!");
    }
}