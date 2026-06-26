class Inner1{
    void m1(){
        System.out.println("FIRST INNER CLASS");
    }
    class Inner2{
        void m2(){
            System.out.println("SECOND INNER CLASS");
        }

    }
}

public class InnerClassSample {
    public static void main(String args[]){
        Inner1 obj1=new Inner1();
        obj1.m1();
        Inner1.Inner2 obj2=obj1.new Inner2();
        obj2.m2();

    }
}
