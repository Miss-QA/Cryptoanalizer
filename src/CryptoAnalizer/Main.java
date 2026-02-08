package CryptoAnalizer;

import java.util.Scanner;

public class Main {
    static FileEncryptor fileEncryptor = new FileEncryptor();
    static FileDecryptor fileDecryptor = new FileDecryptor();
    static BruteForcer bruteForcer = new BruteForcer();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- CRYPTOANALIZER MENU ---");
        System.out.println("1. Encrypt text (data.txt)");
        System.out.println("2. Decrypt text");
        System.out.println("3. Break the shift (Brute Force)");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            return;
        }

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> {
                System.out.println("Enter the key:");
                int key = scanner.nextInt();
                fileEncryptor.encryptFile(key);
            }

            case 2 -> {
                System.out.println("Enter the name of the encrypted file:");
                String fileName = scanner.nextLine().trim();
                System.out.println("Enter the key:");
                int key = scanner.nextInt();
                fileDecryptor.decryptFile(fileName, key);
            }
            case 3 -> {
                System.out.println("Enter the name of the encrypted file to break:");
                String fileName = scanner.nextLine().trim();
                bruteForcer.bruteForce(fileName);
            }
            default -> System.out.println("Wrong choice!");
        }
    }
}


    /*________________________________________________________

        if(choice ==1)

    {
        System.out.println("Enter the key:");
        int key = scanner.nextInt();

        fileEncryptor.encryptFile(key);

    } else if(choice ==2)

    {
        scanner.nextLine(); // Очистка буфера после nextInt()

        System.out.println("Enter the name of the encrypted file:");
        String inputName = scanner.nextLine().trim();

        // Проверка существует ли такой файл


        System.out.println("Enter the key:");
        int key = scanner.nextInt();

        String outputName = "decrypted_" + timestamp + ".txt";

        // Вызываем метод
        service.decryptFile(inputName, outputName, key);

        System.out.println("Your file is decrypted: " + Path.of(outputName).toAbsolutePath());
    } else if(choice ==3)

    {
        scanner.nextLine();
        System.out.println("Enter the name of the encrepted file to break:");
        String inputName = scanner.nextLine().trim();

        String outputName = "bruteForce_" + timestamp + ".txt";

        service.bruteForce(outputName);
    }
}
}*/