 interface A1 {
    int a=10;
    void name();
    void place();

    
}
interface A3 extends A1{
    int b=10;
}
class A2 implements A3{
    public  void name(){
        System.out.println("MEGHANADH");

     }
    public  void place(){
        System.out.println("YELLAMANCHILI");
     }
}







public class ConceptOfInterface {
    public static void main(String args[]){
        A2 obj=new A2();
        obj.name();
        obj.place();
        
        System.out.println(A3.b);
         System.out.println(A3.a);


    }
    
}
