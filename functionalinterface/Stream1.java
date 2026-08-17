package functionalinterface;
import java.util.*;

public class Stream1 {

     public static void main(String[] args) {
        List<Integer> l1=List.of(10,20,30,40);
       
        Optional<Integer> x=l1.stream()
          //.reduce((e1,e2)->e1+e2 ).ifPresent(System.out::println);
.reduce((e1,e2)->e1*e2 );
System.out.println(x);
//
List<String> l2=List.of("hi ","this ","is ","your ","boss.");
       
       String s= l2.stream()
           .reduce("" ,(e1,e2)->e1+e2 );
            System.out.println(s);

     }     
}

