/* this program explains about the static varaibles  */
import java.util.*;
class StaticVaraibles{
    String name;
    int number;
    static int number1; 
    void show(){
        System.out.println(number+" "+name+" "+number1);
    }
    
    public static void main(String args[]){
        StaticVaraibles obj1=new StaticVaraibles();
        obj1.name="meghanadh";
        obj1.number=10;
        StaticVaraibles.number1=1122;
        StaticVaraibles obj2=new StaticVaraibles();
                  obj2.name="munnnabhao";
                  obj2.number=123;
                  
                  obj1.show();
                  obj2.show();
    }
}
/* C:\MeghanadhFiles\CORE JAVA\STATIC AND STATIC RELATED CONCEPTS>java StaticVaraibles.java
10 meghanadh 1122
123 munnnabhao 1122 */