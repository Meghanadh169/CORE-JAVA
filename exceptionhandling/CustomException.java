import java.util.*;

class  MyException extends Exception{
    MyException(){
        super("Custom Exception Triggered");
    }
    

}




public class CustomException {
    public static void main(String args[]){
    int j=20;
    int k=20;

    try{
        int m=j/k;
        if(m==1){
            throw new MyException();

        }

    }
    catch(MyException e){
        System.out.println( e);
    }

} 
}
