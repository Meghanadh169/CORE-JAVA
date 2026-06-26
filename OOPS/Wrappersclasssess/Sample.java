import java.util.*;
public class Sample {

    public static void main(String args[]){
        int num=10;
        Integer N1=new Integer(num);   //manual boxing

        System.out.println(N1);
        int a=N1.intValue();          //manual unboxing




        // NOW SEE ABOUT AUTOBOXING,AUTO UNBOXING;
        int number1=110;
        Integer number2=number1;
        System.out.println(number2);// auto boxing


        int number3=number2+1;
        System.out.println(number3);

    }
}