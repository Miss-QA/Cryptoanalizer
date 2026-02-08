package CryptoAnalizer;

public class Encryptor {
    public String encrypt(String text, int key) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char symbol = text.charAt(i);
            char encryptedSymbol = shift(symbol, key);
            result.append(encryptedSymbol);
        }
        return result.toString();
    }

    public String decrypt(String text, int key) {
        return encrypt(text, -key);
    }

    private char shift(char symbol, int key) {
        int index = Alphabet.ALPHABET.indexOf(symbol);
        if (index == -1) {
            return symbol;
        }

        int length = Alphabet.ALPHABET.length();
        int newIndex = (index + key % length + length) % length;
        return Alphabet.ALPHABET.charAt(newIndex);
    }
}