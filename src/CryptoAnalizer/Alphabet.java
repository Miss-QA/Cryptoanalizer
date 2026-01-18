package CryptoAnalizer;

public class Alphabet {
    private static final String RUS = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";
    private static final String ENG = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String SYMBOLS = ".,-;:!";

    public static final String ALPHABET = RUS + RUS.toLowerCase() + ENG + ENG.toLowerCase() + SYMBOLS;
}
