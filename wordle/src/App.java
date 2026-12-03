import java.util.Scanner;
import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        String word = inp.nextLine();
        char[] letter = word.toCharArray();
        String[] possibleWords = {"apple", "crown", "pizza", "horse", "three", "seven"};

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
