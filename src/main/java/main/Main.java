package main;

import obliterated.Obliterated;
import obliterated.Test;

import java.util.Arrays;

public final class Main {
    static void main(String[] args) {
        for (String arg : args) {
            if (arg.equalsIgnoreCase("test")) {
                Test.init();
                return;
            }
        }

        Obliterated.init();
    }
}
