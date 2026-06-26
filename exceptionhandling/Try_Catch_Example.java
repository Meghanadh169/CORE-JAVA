import java.util.*;
class Try_Catch_Example{
    public static void main(String args[]){
        int j=10;
        int i=0;
        try{
            int sum=j/i;
            System.out.println(sum);
        }
        catch(Exception e){
            System.out.println("something went wrong");
        }
        System.out.println(j);

    }
}