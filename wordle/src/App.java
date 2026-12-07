import java.util.Scanner;
import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        String word = inp.nextLine();
        char[] letter = word.toCharArray();
        String[] possibleWords = {"apple", "brain", "caned", "caped", "crepe", "crown", "pizza", "plant", "haunt", "horse", "three", "seven", 
                                  "whole", "where", "blunt", "grant", "loner", "toner", "young", "youth", "crank", "crack", "clank", "slack", 
                                  "blame", "stung", "sling", "along", "plank", "tranq", "trunk", "green", "plink", "blink", "front", "fling", 
                                  "stand", "erect", "elect", "train", "frame", "reach", "slang", "ultra", "zebra", "while", "drape", "white", 
                                  "blank", "black", "niche", "eight", "great", "claim", "trade", "moist", "beast", "lilac", "tulip", "hider", 
                                  "wring", "under", "quill", "quilt" "quant", "quint", "beard", "board", "vault", "enact", "intro", "joint", 
                                  "drink", "drank", "bland", "nitro", "turbo", "stink", "stand", "moose", "goose", "bleed", "greed", "mince",
                                  "wince"};
                                    // plural words ending in s have not been added yet

        if (word.length() == 5) {
            for (int i = 0; i < 5; i++) {
                                            // add if statement to check if all first letters of possibleWords
                                            // matches the first letter from the given word
                System.out.println(letter[i]);
                inp.close();
            }
        }
    }
}
