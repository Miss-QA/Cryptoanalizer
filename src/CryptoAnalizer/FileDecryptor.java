package CryptoAnalizer;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileDecryptor {
    private static final Encryptor encryptor = new Encryptor();
    private static final FileProcessor fileProcessor = new FileProcessor();
    private static final FileHelper filehelper = new FileHelper();
    private static final MessageViewer messageViewer = new MessageViewer();

    public void decryptFile(String textName, int key) {

        if (!Files.exists(Path.of(textName))) {
            System.out.println("ERROR: File '" + textName + "' not found! Check the name.");
            return;
        }

        List<String> textFromFile = fileProcessor.readLines(textName);
        String decryptedText = encryptor.decrypt(String.join(System.lineSeparator(), textFromFile), key);
        String outputName = filehelper.generateDecryptedFileName();

        fileProcessor.writeLines(outputName, decryptedText);
        messageViewer.sendSuccessDecryptedMessage(outputName);
    }
}