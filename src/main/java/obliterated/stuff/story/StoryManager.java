package obliterated.stuff.story;

import obliterated.Obliterated;
import obliterated.stuff.story.places.Apartment;
import obliterated.stuff.story.stages.StageOne;
import obliterated.stuff.story.stages.StageTwo;
import obliterated.stuff.utils.FormattingUtility;

import java.util.ArrayList;
import java.util.List;

public final class StoryManager {
    private static final List<Stage> stages = new ArrayList<>();

    public static final Apartment apartment = new Apartment("Blinx");

    private static int num = 1;

    public static void init() {
        if (stages.isEmpty()) {
            stages.add(new StageOne());
            stages.add(new StageTwo());
        }
    }

    public static void chronologicalOrder(String saveContents) {
        updateStage(saveContents);

        for (Stage stage : stages) {
            printChapterChange(num, stage);
            stage.run();
            Obliterated.saveLoader.writeToSave("" + num);
            num++;
        }
    }

    private static void printChapterChange(int num, Stage stage) {
        System.out.println("------ Chapter " + num + ": " + FormattingUtility.italicString(stage.getTitle()) + " ------");
    }

    private static void updateStage(String saveContents) {
        int index = 0;
        for (Stage stage : stages) {
            if (Integer.parseInt(saveContents) >= index) {
                stage.complete = true;
            }

            index++;
        }
    }
}
