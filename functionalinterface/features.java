package functionalinterface;

interface MathUtil {

    static int add(int a, int b) {
        return a + b;
    }

    static int max(int a, int b) {
        return Math.max(a, b);
    }

    static boolean isEven(int n) {
        return n % 2 == 0;
    }
}
@FunctionalInterface
interface AddOperation {
    int apply(int a, int b);
}

@FunctionalInterface
interface MaxOperation {
    int apply(int a, int b);
}

@FunctionalInterface
interface EvenCheck {
    boolean test(int n);
}



public class features {

    public static void main(String[] args) {

        // Method reference to static add method
        AddOperation addOp = MathUtil::add;
        System.out.println("Addition: " + addOp.apply(10, 20));

        // Method reference to static max method
        MaxOperation maxOp = MathUtil::max;
        System.out.println("Maximum: " + maxOp.apply(15, 25));

        // Method reference to static isEven method
        EvenCheck evenCheck = MathUtil::isEven;
        System.out.println("Is 8 even? " + evenCheck.test(8));
        System.out.println("Is 7 even? " + evenCheck.test(7));
    }
}


