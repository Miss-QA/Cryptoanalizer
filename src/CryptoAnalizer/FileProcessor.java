package CryptoAnalizer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FileProcessor {

    private static final Path INPUT_PATH = Path.of("data.txt");

    public List<String> readLines(String path) {
        try {
            return Files.readAllLines(Path.of(path));
        } catch (IOException e) {
            throw new RuntimeException("Error when read file " + path);
        }
    }

    public void writeLines(String outputPath, String text) {
        try {
            Files.writeString(Path.of(outputPath), text);
        } catch (IOException e) {
            throw new RuntimeException("Error when write file " + INPUT_PATH);
        }
    }

    public String readFirstLinesFromText(String inputPath, int numberOfLines) {
        try {
            try (Stream<String> lines = Files.lines(Path.of(inputPath))) {
                return lines
                        .limit(numberOfLines)
                        .collect(Collectors.joining());
            }
        } catch (
                IOException e) {
            throw new RuntimeException("BruteForce ERROR: " + e.getMessage());
        }
    }
}