package obliterated.test;

import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.json.simple.JSONObject;
import org.json.simple.JSONValue;

public class JsonSaver {
    private final String currentPath = System.getProperty("user.dir");
    private final String jsonFilePath = currentPath + File.separator + "test.json";

    public void init() {
        try {
            final Path path = Path.of(jsonFilePath);
            final JSONObject jsonObject = new JSONObject();

            if (!Files.exists(path)) {
                File saveFile = new File(jsonFilePath);
                if (saveFile.createNewFile()) {
                    jsonObject.put("name", new String("Unknown"));

                    Files.writeString(path, jsonObject.toJSONString());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void writeToJson(JsonRecord... records) {
        try {
            final Path path = Path.of(jsonFilePath);
            final JSONObject jsonObject = new JSONObject();
            if (Files.exists(path)) {
                for (JsonRecord record : records) {
                    jsonObject.put(record.key(), record.value());
                }

                Files.writeString(path, jsonObject.toJSONString());
            } else {
                throw new FileNotFoundException("Could not find json");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getJsonContents() {
        try {
            final Path path = Path.of(jsonFilePath);
            if (Files.exists(path)) {
                return Files.readString(path);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }
}
