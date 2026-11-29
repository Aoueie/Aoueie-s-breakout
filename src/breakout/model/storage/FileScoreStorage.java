package breakout.model.storage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileScoreStorage implements HighScoreStorage {

    private final Path filePath;

    public FileScoreStorage(String fileName) {
        this.filePath = Path.of(fileName);
    }

    @Override
    public int loadHighScore() {
        if (Files.notExists(filePath)) {
            return 0;
        }
        try {
            String content = Files.readString(filePath).trim();
            if (content.isEmpty()) {
                return 0;
            }
            return Integer.parseInt(content);
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
    }

    @Override
    public void saveHighScore(int score) {
        int currentHigh = loadHighScore();
        if (score > currentHigh) {
            try {
                Files.writeString(filePath, String.valueOf(score));
            } catch (IOException e) {
            }
        }
    }
}