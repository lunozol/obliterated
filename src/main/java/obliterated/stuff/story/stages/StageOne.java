package obliterated.stuff.story.stages;

import obliterated.Obliterated;
import obliterated.stuff.story.Stage;
import obliterated.stuff.story.StoryManager;
import obliterated.stuff.utils.FormattingUtility;

import java.util.Scanner;

public class StageOne extends Stage {

    @Override
    public void run() {
        try {
            println("Welcome to " + Obliterated.NAME, "???");
            println("The Terminal game where you do what the game asks you and that's about it", "???");

            print("I didn't get your name, what is it?: ", "???");
            String name = scanner.nextLine();
            Obliterated.player.setName(name);

            println("Hello " + name + "!", "???");
            println("Okay so moving on", "???");
            println("We live in a town called Orchitera", "???");
            println("It's a pretty dark and boring place", "???");
            println("Hope you enjoy your stay here and see ya later", "???");
            println("Wait before you go, my name is Blinx!", "???");

            StoryManager.apartment.visit();
            complete = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public String getTitle() {
        return "Introduction";
    }
}
