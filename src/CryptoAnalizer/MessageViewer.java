package CryptoAnalizer;

public class MessageViewer {

    private static final String BRUTEFORCE_ERROR_MESSAGE = "Unfortunately, the key wasn't found.";

    public void sendSuccessBruteForceMessage(int key) {
        System.out.println("The key is : " + key);
    }

    public void sendErrorBrutForceMessage() {
        System.out.println(BRUTEFORCE_ERROR_MESSAGE);
    }

    public void sendSuccessEncryptedMessage(String outputFileName) {
        System.out.println("Done! Your encrypted text is here: " + outputFileName);
    }

    public void sendSuccessDecryptedMessage(String outputFileName) {
        System.out.println("Success! The decrypted text is saved to: " + outputFileName);
    }
}