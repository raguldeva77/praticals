public class CountWords {

    public static void main(String[] args) {
        

        String sentence = "This is ragul";

        String words[] = sentence.split(" ");

        System.out.println("Sentence: " + sentence);
        System.out.println("Number of words: " + words.length);
    }
}