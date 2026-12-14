import java.util.Scanner;

import javax.lang.model.util.ElementScanner14;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        String randString = "placeholder";
        randString = generateWord(randString);
        System.out.println("the chosen word is " + randString);
        Scanner inp = new Scanner(System.in);
        String inputtedWord = inp.nextLine();
        char[] inputtedLetters = inputtedWord.toCharArray();
        // plural words ending in s have not been added yet
        for (int i = 0; i < inputtedWord.length(); i++) { // add i up by 1 depending on how long the word is
            for (int j = 0; j < randString.length(); j++) {
                if (i == j) {
                    System.out.println("letter " + i++ + " is in word!");
                    continue;
                }
                if (i != j) {
                    System.out.println("letter " + i++ + "is not in word!");
                    continue;
                }
            }
        }
        inp.close();
    }

    public static String generateWord(String randString) {
        String[] possibleWords = { "apple", "brain", "caned", "caped", "crepe", "crown", "pizza", "plant", "haunt",
                "horse", "three", "seven",
                "whole", "where", "blunt", "grant", "loner", "toner", "young", "youth", "crank", "crack", "clank",
                "slack",
                "blame", "stung", "sling", "along", "plank", "tranq", "trunk", "green", "plink", "blink", "front",
                "fling",
                "stand", "erect", "elect", "train", "frame", "reach", "slang", "ultra", "zebra", "while", "drape",
                "white",
                "blank", "black", "niche", "eight", "great", "claim", "trade", "moist", "beast", "lilac", "tulip",
                "hider",
                "wring", "under", "quill", "quilt", "quant", "quint", "beard", "board", "vault", "enact", "intro",
                "joint",
                "drink", "drank", "bland", "nitro", "turbo", "stink", "stand", "moose", "goose", "bleed", "greed",
                "mince", "waink", "flint", "pizza",
                "wince" };

        return randString = possibleWords[(int) (Math.random() * possibleWords.length)];
        // get a random word from the list
    }
}