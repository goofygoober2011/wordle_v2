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
                                  "wring", "under", "quill", "quilt", "quant", "quint", "beard", "board", "vault", "enact", "intro", "joint", 
                                  "drink", "drank", "bland", "nitro", "turbo", "stink", "stand", "moose", "goose", "bleed", "greed", "mince",
                                  "wince", "lance", "dance", "pride", "slide", "spill", "split", "cling", "flash", "clash", "class", "reach",
                                  "teach", "beach", "leech", "speak", "sheep", "sleek", "sleet", "cheat", "sheet", "hitch", "pitch", "witch",
                                  "watch", "batch", "greek", "creek", "sneak", "saint", "grate", "plate", "spike", "might", "night", "feint",
                                  "taint", "bride", "glide", "voice", "shine", "ender", "adieu", "audio", "eagle", "easel", "eager", "anger",
                                  "hater", "later", "liver", "lover", "lower", "power", "tower", "water", "wager", "waved", "waist", "mulch",
                                  "latch", "catch", "match", "arise", "stare", "crane", "slate", "stern", "heart", "arose", "house", "aisle",
                                  "raise", "steam", "least", "chest", "braid", "guest", "pylon", "sword", "guard", "fence", "flour", "panic",
                                  "plaza", "graze", "glaze", "study", "dream", "wound", "bound", "mango", "found", "leant", "grain", "frame",
                                  "blaze", "worst", "organ", "flute", "brine", "slime", "slice", "price", "prick", "gleam", "clean", "cream",
                                  "straw", "blink", "flame", "after", "alien", "alive", "align", "shave", "smong", "alter", "olive", "alarm",
                                  "bench", "birth", "booth", "stain", "sonic", "plane", "range", "swing", "grave", "judge", "sugar", "honey",
                                  "sweat", "money", "blood", "lover", "water", "prick", "blink", "reign", "afire", "graze", "grain", "neigh",
                                  "sadly", "first", "third", "aside", "fifth", "sixth", "ninth", "tenth", "twice", "thick", "think", "thief",
                                  "throb", "thunk", "throw", "threw", "thing", "input", "inbox", "indie", "grand", "globe", "glory", "gloss",
                                  "glove", "gloat" };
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
