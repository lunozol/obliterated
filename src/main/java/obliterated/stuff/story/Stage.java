package obliterated.stuff.story;

import obliterated.stuff.utils.FormattingUtility;

import java.util.Scanner;

public abstract class Stage {
    public boolean complete = false;
    public Scanner scanner = new Scanner(System.in);

    public abstract void run();
    public abstract String getTitle();

    public void println(String string, String character) {
        String output = FormattingUtility.italicString(character) + " > " + string;

//        for (char c : output.toCharArray()) {
//            System.out.print(c);
//            sleep(1);
//        }
        System.out.println(output);
        sleep(output.length());

//        System.out.print("\n");
    }

    public void print(String string, String character) {
        String output = FormattingUtility.italicString(character) + " > " + string;

//        for (char c : output.toCharArray()) {
//            System.out.print(c);
//            sleep(1);
//        }

        System.out.print(output);
        sleep(output.length());
    }

    public void sleep(int stringLength) {
        try {
            long millis = 75L * stringLength;
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            System.err.println(e);
        }
    }
}
