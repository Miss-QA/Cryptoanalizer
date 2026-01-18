package CryptoAnalizer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CaesarShift {
    public char shift(char symbol, int key) {
        int index = Alphabet.ALPHABET.indexOf(symbol);
        if (index == -1) {
            return symbol;
        }

        int length = Alphabet.ALPHABET.length();
        int newIndex = (index + key % length + length) % length;
        return Alphabet.ALPHABET.charAt(newIndex);
    }

    public String encrypt(String text, int key) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char symbol = text.charAt(i);
            char encryptedSymbol = shift(symbol, key);
            result.append(encryptedSymbol);
        }
        return result.toString();
    }

    public void encryptFile(String inputPath, String outputPath, int key) {
        try {
            List<String> lines = Files.readAllLines(Path.of(inputPath));
            List<String> encryptedLines = new ArrayList<>();
            for (String line : lines) {
                String encrypted = encrypt(line, key);
                encryptedLines.add(encrypted);
            }
            Files.write(Path.of(outputPath), encryptedLines);
            System.out.println("The file is encrypted successfully!");
        } catch (IOException e) {
            System.out.println("Error while processing the file: " + e.getMessage());
        }
    }

    public String decrypt(String text, int key) {
        return encrypt(text, -key);
    }

    public void decryptFile(String inputPath, String outputPath, int key) {
        encryptFile(inputPath, outputPath, -key);
    }

//    private boolean isValid(String text) {
//        String[] words = text.split(" ");
//        if (words.length > 2) {
//            String lowerText = text.toLowerCase();
//            boolean hasCommonVavels = lowerText.contains("о") || lowerText.contains("а") || lowerText.contains("е")
//                    || lowerText.contains("i") || lowerText.contains("a") || lowerText.contains("e");
//
//            if(!hasCommonVavels){
//                return false;
//            }
//            for (String word : words) {
//                if (word.length() > 25) {
//                    return false;
//                }
//            }
//            return true;
//        }
//        return false;
//    }


    public void bruteForce(String inputPath, String outputPath) {
        try {
            List<String> lines = Files.readAllLines(Path.of(inputPath));
            //String example = lines.get(0);
            StringBuilder strBuilder = new StringBuilder();

            for (int i = 0; i < Math.min(lines.size(), 5); i++) {
                strBuilder.append(lines.get(i)).append(" ");
            }
            String example = strBuilder.toString();

            int bestKey = 0;
            int maxPoints = -1000;
            int alphabetSize = Alphabet.ALPHABET.length();

            for (int k = 1; k < alphabetSize; k++) {
                String decoded = encrypt(example, -k);
                int currentPoints = calculatePoints(decoded);
                if (currentPoints > maxPoints) {
                    maxPoints = currentPoints;
                    bestKey = k;
                }
            }
            if (maxPoints > -50) {
                System.out.println("The key is : " + bestKey);
                decryptFile(inputPath, outputPath, bestKey);
            } else {
                System.out.println("Unfortunately, the key wasn't found.");
            }
        } catch (
                IOException e) {
            System.out.println("BruteForce ERROR: " + e.getMessage());
        }
    }


    private int calculatePoints(String text) {
        int points = 0;
        String lower = text.toLowerCase();

        String[] punctuation = {", ", ". ", "! ", "? ", ": ", "; "};
        for (String p : punctuation) {
            if (text.contains(p)) points += 15;
        }
        String[] commonWords = {" и ", " в ", " на ", " не ", " что ", " я ", " the ", " to ", " and "};
        for (String word : commonWords) {
            if (lower.contains(word)) points += 10;
        }
        String[] impossiblePairs = {"ьь", "ьъ", "ъъ", "ыь", "йь", "щщ", "шшш"};
        for (String pair : impossiblePairs) {
            if (lower.contains(pair)) points -= 50;
        }
        if (lower.contains(" ь") || lower.contains(" ъ") || lower.contains(" ы")) {
            points -= 30;
        }
        String[] words = text.split(" ");
        for (String word : words) {
            if (word.length() > 25) points -= 100;
        }

        return points;
    }
}
