class Aplus{
    public Aplus(){
        System.out.println("MEGHANADH");// default constructor;
    }
    public Aplus(int a, String name){
        System.out.println(a + " "+ name);// PERAMETARIZED CONSTRUCTOR;
    }
}


public class ConstructorsInJava {
    public static void main(String args[]){
        Aplus obj=new Aplus();
        Aplus obj1=new Aplus(10,"MUNNA");


    }
}
