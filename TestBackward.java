
public class TestBackward {

    public static void main(String[] args) {

        BackwardString sentence =
                new BackwardString("Java programming is powerful");

        System.out.println("Original reversed text: " + sentence);

        System.out.println("Length: " + sentence.length());

        System.out.println("Character at index 2: " + sentence.charAt(2));

        System.out.println("Subsequence (0-4): " + sentence.subSequence(0,4));

        System.out.println("Using toString(): " + sentence.toString());
        System.out.println(sentence);
    }
}