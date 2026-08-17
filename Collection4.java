import java.util.*;

public class Collection4 { 
    public static void main(String[] args) {

        Map<Integer, String> n = new HashMap<>();

        n.put(2, "ram");
        n.put(1, "harsh");
        n.put(4, "dev");
        n.put(3, "abhinav");

        System.out.println(n);

        n.put(null, "shyam");   // HashMap allows one null key
        n.put(5, null);         // instead of undefined variable 's'

        System.out.println(n);

        n.put(null, null);      // overwrites previous null key value
        System.out.println(n);

        System.out.println(n);

        System.out.println(n.containsKey(7));   // fixed method name
        System.out.println(n.containsValue("site"));

        System.out.println(n.keySet());
        System.out.println(n.values());         // fixed method
    }
}