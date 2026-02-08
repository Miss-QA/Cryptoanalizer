package CryptoAnalizer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileHelper {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss");

    public String generateEncryptedFileName() {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        return "encrypted_" + timestamp + ".txt";
    }

    public String generateDecryptedFileName() {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        return "decrypted_" + timestamp + ".txt";
    }
}