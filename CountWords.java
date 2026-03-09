public class CountWords {

    public static void main(String[] args) {

        String sentence = "this is ragul from cs department";

 
        sentence = sentence.toUpperCase();

        String words[] = sentence.split(" ");

        System.out.println("Sentence in Uppercase: " + sentence);
        System.out.println("Number of words: " + words.length);
    }
}


