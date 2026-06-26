import java.util.*;
public class ThrowKeyword {
    public static void main(String args[]){
        int i=10;
        int j=10;
        try{
            int sum=i/j;
            if(sum==1){
                throw new Exception();
            }
        }
        catch(Exception e){
            System.out.println("something went wrong");
        }
    }
    
}
