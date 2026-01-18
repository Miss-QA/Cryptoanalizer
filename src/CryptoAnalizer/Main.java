package CryptoAnalizer;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CaesarShift service = new CaesarShift();

        System.out.println("--- CRYPTOANALIZER MENU ---");
        System.out.println("1. Encrypt text (data.txt)");
        System.out.println("2. Decrypt text");
        System.out.println("3. Break the shift (Brute Force)");

        int choice = scanner.nextInt();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss");
        String timestamp = LocalDateTime.now().format(formatter);

        if (choice == 1) {
            System.out.println("Enter the key:");
            int key = scanner.nextInt();

            String outputFileName = "encrypted_" + timestamp + ".txt";

            service.encryptFile("data.txt", outputFileName, key);

            System.out.println("Done! Your encrypted text is here: " + outputFileName);
        } else if (choice == 2) {
            scanner.nextLine(); // Очистка буфера после nextInt()

            System.out.println("Enter the name of the encrypted file:");
            String inputName = scanner.nextLine().trim();

            // Проверка существует ли такой файл
            if (!Files.exists(Path.of(inputName))) {
                System.out.println("ERROR: File '" + inputName + "' not found! Check the name.");
                return;
            }

            System.out.println("Enter the key:");
            int key = scanner.nextInt();

            String outputName = "decrypted_" + timestamp + ".txt";

            // Вызываем метод
            service.decryptFile(inputName, outputName, key);

            System.out.println("Your file is decrypted: " + Path.of(outputName).toAbsolutePath());
        } else if (choice == 3) {
            scanner.nextLine();
            System.out.println("Enter the name of the encrepted file to break:");
            String inputName = scanner.nextLine().trim();

            String outputName = "bruteForce_" + timestamp + ".txt";

            service.bruteForce(inputName, outputName);
        }
    }
}