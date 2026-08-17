package functionalinterface;

interface int1 {
    void show();
}

class Demo{
    public static void display() {
        System.out.println("referance to static method");
    }
}
public class methref1 {

    public static void main(String[] args) {
        int1 il=Demo::display;
        il.show();
    }
}
