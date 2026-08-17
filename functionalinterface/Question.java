package functionalinterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Question {
    public static void main(String[] args) {

        int arr[] = {3, 4, 7, 49, 89, 43, 80};

        // IntStream from array
        IntStream s = Arrays.stream(arr);
        s.forEach(x -> System.out.println(x));

        // Stream using Stream.of()
        Stream<Integer> s2 = Stream.of(2, 5, 45, 34);
        s2.forEach(x -> System.out.println(x));

        // Stream from List
        List<Integer> l3 = new ArrayList<>();
        l3.add(45);
        l3.add(89);
        l3.add(23);
        l3.add(70);

        Stream<Integer> s3 = l3.stream();
        s3.forEach(x -> System.out.println(x));
    }
}