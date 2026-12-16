package obliterated;

import obliterated.test.JsonRecord;
import obliterated.test.JsonSaver;

public class Test {
    private final static JsonSaver saver = new JsonSaver();

    public static void init() {
        saver.init();
        saver.writeToJson(new JsonRecord("key", "aaaa"), new JsonRecord("key2", "valueeee"));
        System.out.println(saver.getJsonContents());
    }
}
