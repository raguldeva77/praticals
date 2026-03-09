public class CountWords {

    public static void main(String[] args) {

        // Hardcoded string instead of user input
        String sentence = "this is ragul from cs department";

        // Convert lowercase to uppercase
        sentence = sentence.toUpperCase();

        String words[] = sentence.split(" ");

        System.out.println("Sentence in Uppercase: " + sentence);
        System.out.println("Number of words: " + words.length);
    }
}
