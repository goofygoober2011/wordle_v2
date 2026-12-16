
import java.util.Scanner;

public class App {

    static String[] possibleWords = { "apple", "brain", "caned", "caped", "crepe", "crown", "pizza", "plant", "haunt", "horse", "three", "seven", 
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
                                  "glove", "gloat", "honed", "bleed", "bleep", "bless", "blend", "blimp", "blond", "blurb", "blush", "bland",
                                  "feast", "yeast", "mazed", "saber", "saved", "daisy", "dazed", "fazed", "gazed", "hazed", "right", "truth",
                                  "wrong", "swirl", "whelp", "whale", "which", "witch", "hitch", "fired", "wired", "widen", "wiper", "whisp",
                                  "lanky", "risky", "sandy", "saucy", "tasty", "tangy", "salty", "soggy", "zesty", "spicy", "sappy", "silly",
                                  "happy", "elder", "cider", "baker", "baked", "biker", "bison", "binge", "bingo", "dingo", "diver", "diner",
                                  "drive", "drone", "dusty", "musty", "fuzzy", "fizzy", "jumpy", "jolly", "jazzy", "lucky", "lumpy", "hater",
                                  "hated", "hobby", "goner", "gamer", "drama", "gravy", "final", "vital",
                                
                                };
                                  // no plural words
    static String generateWord(String randString) {
                return randString = possibleWords[(int) (Math.random() * possibleWords.length)];
        // get a random word from the list
                            }
    public static void main(String[] args) {
        String randString = generateWord("words");


        Scanner inp = new Scanner(System.in);
        for (int attempt = 1; attempt <= 6; attempt++) {
            System.out.println("Attempt " + attempt + ": Please enter a 5 letter word.");
            String inputtedWord = inp.nextLine().toLowerCase();
            boolean validWord = false;
            for (String word : possibleWords) {
                if (word.equals(inputtedWord)) {
                    validWord = true;
                    break;
                }
            }
            if (validWord == false) {
                System.out.println("That word is not in the created word list. Please try again.");
                attempt--;
                continue;
            }
        char[] inputtedLetters = inputtedWord.toCharArray();
           if (inputtedWord.length() != randString.length()) {
            System.out.println("Please enter a 5 letter word.");
            attempt--; // incorrect letter count doesnt use up attempts
            continue;
        }
         if (inputtedWord.equals(randString)) {
                System.out.println ("That's correct! The word was " + randString + ".");
                return; // ends code if word is guessed correctly
            }
        for (int i = 0; i < inputtedWord.length(); i++) {
            char letter = inputtedLetters[i];

            if (letter == randString.charAt(i)) {
                System.out.println(letter + " = letter is in the correct spot");
            } else if (randString.indexOf(letter) != -1) {
                System.out.println(letter + " = letter is in the wrong spot");
            } else {
                System.out.println(letter + " = letter is not in the word");
            }  
        }
            System.out.println(" ");

        if (attempt == 6) {
                System.out.println ("-------------------------------------------");
                System.out.println ("You've used all your attempts... The word was " + randString + ". Better luck next time!");
            }
     
            }
              inp.close();
        


    }
}