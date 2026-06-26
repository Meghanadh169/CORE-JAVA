abstract  class Abs{
    abstract void munna();
    void m1(){
        System.out.print("md");
    }

}
 class Sample11 extends Abs{

    @Override
    void munna() {
      System.out.println("munna");
    }
    

}


public class AbsSample{
    public static void main(String arg[]){
        Sample11 obj1=new Sample11();
        obj1.munna();
        obj1.m1();


    }
}