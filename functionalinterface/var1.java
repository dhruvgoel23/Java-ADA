package functionalinterface;
class Test1{
    Test1(){
    var x=23;
    System.out.println(x);
    }
    String check(){
        var s="hello";
        return s;
    }
}
public class var1 {
    public static void main(String[] args) {
        Test1 t=new Test1();
        t.check();

        for(var i=0;i<=4;i++ ) {
            System.out.println(i);
        }
        
    }
    
}
