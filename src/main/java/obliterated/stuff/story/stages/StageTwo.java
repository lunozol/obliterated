package obliterated.stuff.story.stages;

import obliterated.stuff.story.Stage;

public class StageTwo extends Stage {

    @Override
    public void run() {
        println("What the fuck am i supposed to put here", "Narrator");
        println("Welcome to Orchitera", "Narrator");
        println("There's plenty of stuff to do here!", "Narrator");

        complete = true;
    }

    @Override
    public String getTitle() {
        return "Explore the town";
    }
}
