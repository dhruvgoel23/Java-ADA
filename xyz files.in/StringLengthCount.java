import java.util.Arrays;
import java.util.List;

public class StringLengthCount {
    public static void main(String[] args) {

        List<String> words = Arrays.asList(
                "apple", "banana", "grapes", "watermelon", "kiwi", "pineapple"
        );

        // Count strings with length > 5
        long count = words.stream()
                        .filter(word -> word.length() > 5)
                        .count();

        System.out.println("Number of strings with length > 5: " + count);
    }
}
    

