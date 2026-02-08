package CryptoAnalizer;

import java.util.List;

public class FileEncryptor {
    private static final Encryptor encryptor = new Encryptor();
    private static final FileProcessor fileProcessor = new FileProcessor();
    private static final FileHelper filehelper = new FileHelper();
    private static final MessageViewer messageViewer = new MessageViewer();

    public void encryptFile(int key) {
        String fileName = filehelper.generateEncryptedFileName();

        List<String> textFromFile = fileProcessor.readLines(fileName);
        String encryptedText = encryptor.encrypt(String.join("", textFromFile), key);
        fileProcessor.writeLines(fileName, encryptedText);
        messageViewer.sendSuccessEncryptedMessage(fileName);
    }
}