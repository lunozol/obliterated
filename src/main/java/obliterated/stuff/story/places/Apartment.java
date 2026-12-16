package obliterated.stuff.story.places;

import obliterated.stuff.story.StoryManager;

import java.util.Scanner;

public class Apartment {
    private Scanner scanner = new Scanner(System.in);
    private String owner;
    private boolean hasVisited;

    public Apartment(String owner) {
        this.owner = owner;
    }

    public void visit() {
        if (!hasVisited) {
            System.out.println("Welcome to " + owner +"'s Apartment");
            System.out.println("Here you can sit out before continuing on your adventure!");
            hasVisited = true;
        }

        System.out.print("Send the message q if you're ready to leave: ");
        String respone = scanner.nextLine();
        while (!respone.equals("q")) {
            System.out.println("Sorry I do not understand");
            System.out.print(": ");
            respone = scanner.nextLine();
        }
    }
}
