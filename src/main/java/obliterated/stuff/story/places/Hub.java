package obliterated.stuff.story.places;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import obliterated.Obliterated;
import obliterated.logic.SaveLoader;
import obliterated.stuff.story.StoryManager;

import java.util.Arrays;
import java.util.Scanner;

public class Hub {
    private static Scanner scanner = new Scanner(System.in);

    @RequiredArgsConstructor
    private enum Options {
        STORY("Continue story", 1),
        APARTMENT("Go to Apartment", 2),
        QUIT("Quit", 3);

        private final String name;
        private final int key;
    }

    public static void run() {
        for (var a : Options.values()) {
            System.out.println(a.name + " : " + a.key);
        }

        System.out.print("Which option would you like?: ");
        int key = scanner.nextInt();

        int finalKey = key;
        while (Arrays.stream(Options.values()).noneMatch(o -> o.key == finalKey)) {
            System.out.println("I don't understand :(");
            System.out.print(": ");
            key = scanner.nextInt();
        }

        int finalKey2 = key;
        for (var a : Arrays.stream(Options.values()).filter(o -> o.key != finalKey2).toList()) {
            switch (a) {
                case Options.APARTMENT -> StoryManager.apartment.visit();
                case Options.STORY -> StoryManager.chronologicalOrder(Obliterated.saveLoader.getSave());
                case Options.QUIT ->  System.exit(420);
            }
        }
        run();
    }

}
