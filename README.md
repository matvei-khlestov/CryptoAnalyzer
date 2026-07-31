# Crypto Analyzer

A Java console application that implements the Caesar cipher for text encryption, decryption, and cryptanalysis using the brute-force method.

## Features

- Encrypt text using the Caesar cipher
- Decrypt text with a known key
- Recover encrypted text using brute-force analysis
- Read data from text files
- Save processed data to a new file
- Interactive console menu

## Technologies

- Java 21
- Object-Oriented Programming (OOP)
- File I/O (java.nio.file)
- Git & GitHub

## Project Structure

```
src/
└── com/example/cryptoanalyzer
    ├── app
    │   ├── Application.java
    │   └── ConsoleMenu.java
    ├── cipher
    │   ├── Alphabet.java
    │   └── CaesarCipher.java
    ├── crypto
    │   └── BruteForceAnalyzer.java
    ├── file
    │   └── FileService.java
    ├── model
    │   └── OperationMode.java
    └── Main.java
```

## How It Works

### Encryption

The program shifts each character by the specified key using a custom Russian alphabet with punctuation symbols.

### Decryption

The encrypted text is restored using the same key.

### Brute Force

The program automatically tries every possible key and selects the most likely result based on common Russian words and punctuation patterns.

## Running the Application

Compile and run the project:

```bash
javac src/com/example/cryptoanalyzer/**/*.java
java com.example.cryptoanalyzer.Main
```

Or simply run `Main.java` in IntelliJ IDEA.

## Menu

```
===== Crypto Analyzer =====
1. Encrypt
2. Decrypt
3. Brute Force
0. Exit
```

## Example Workflow

1. Choose **Encrypt**
2. Enter the source file path
3. Enter the destination file path
4. Enter the encryption key
5. The encrypted file will be created.

## Future Improvements

- Frequency analysis
- Support for custom alphabets
- Graphical user interface (GUI)
- Improved text scoring algorithm
- Better exception handling

## Author

Matvei Khlestov
