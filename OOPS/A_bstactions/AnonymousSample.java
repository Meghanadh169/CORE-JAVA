class Main{
    void m2(){
        System.out.println("in Main Class");
    }
}
public class AnonymousSample {
    public static void main(String[] args) {
        Main obj1=new Main()
        {   void m2(){
            System.out.println("IN out of Main");}
        };
        obj1.m2();
    }
    
}
