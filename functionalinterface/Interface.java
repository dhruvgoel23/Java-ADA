package functionalinterface;

interface Explore{
    void display();
}
    public class Interface {
        public static void main (String[] args){
            Explore n = ()-> {
                System.out.println("hello");
                System.out.println("world");
            };
            n.display();

        }
    
}
