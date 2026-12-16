package obliterated;

import obliterated.logic.SaveLoader;
import obliterated.stuff.entity.entitytypes.EntityPlayer;
import obliterated.stuff.story.StoryManager;

public class Obliterated {
    public static String NAME = "Obliterated";
    public static EntityPlayer player = new EntityPlayer("Unknown");
    public static final SaveLoader saveLoader = new SaveLoader();

    public static void init() {
        saveLoader.init();
        String saveContent = saveLoader.getSave();

        StoryManager.chronologicalOrder(saveContent);
        System.out.println("aaa");
    }
}
