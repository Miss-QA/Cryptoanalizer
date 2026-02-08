package CryptoAnalizer;

public class BruteForcer {

    private static final int MINIMAL_REQUIRED_THRESHOLD = -50;
    private final MessageViewer messageViewer = new MessageViewer();
    private final FileProcessor fileProcessor = new FileProcessor();
    private final Encryptor encryptor = new Encryptor();

    public void resolveClientMessage(BruteForceResult bruteForceResult) {
        if (bruteForceResult.getMaxPoints() > MINIMAL_REQUIRED_THRESHOLD) {
            messageViewer.sendSuccessBruteForceMessage(bruteForceResult.getSuggestedKey());
        } else {
            messageViewer.sendErrorBrutForceMessage();
        }
    }

    public void bruteForce(String inputPath) {
        String textOnFirstFiveLines = fileProcessor.readFirstLinesFromText(inputPath, 5);
        BruteForceResult bruteForceResult = resolveBestBruteForcedKey(textOnFirstFiveLines);
        resolveClientMessage(bruteForceResult);
    }

    private BruteForceResult resolveBestBruteForcedKey(String textOnFirstFiveLines) {
        int bestKey = 0;
        int maxPoints = -1000;
        int alphabetSize = Alphabet.ALPHABET.length();

        for (int k = 1; k < alphabetSize; k++) {
            String decoded = encryptor.decrypt(textOnFirstFiveLines, k);
            int currentPoints = calculatePoints(decoded);
            if (currentPoints > maxPoints) {
                maxPoints = currentPoints;
                bestKey = k;
            }
        }

        return new BruteForceResult(bestKey, maxPoints);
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