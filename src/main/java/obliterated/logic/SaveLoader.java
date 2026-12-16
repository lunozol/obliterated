package obliterated.logic;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class SaveLoader {
    private final String directoryPath = System.getProperty("user.dir") + File.separator + "obliterated";
    private final String saveFilePath = directoryPath + File.separator + "save.obl";

    public void init() {
        try {
            File directory = new File(directoryPath);
            boolean directoryCreated = directory.mkdir();

            if (directoryCreated) {
                File saveFile = new File(saveFilePath);
                boolean saveFileCreated = saveFile.createNewFile();

                if (!saveFileCreated) {
                    if (!Files.exists(Path.of(saveFilePath))) {
                        System.err.println("Unable to make save file");
                    }
                }
            } else {
                if (!Files.exists(Path.of(directoryPath))) {
                    System.err.println("Unable to create directory");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getSave() {
        try {
            Path path = Path.of(saveFilePath);

            if (Files.exists(path)) {
                return Files.readString(path);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return null;
    }

    public void writeToSave(String content) {
        try {
            Path path = Path.of(saveFilePath);

            if (Files.exists(path)) {
                Files.writeString(path, content);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
