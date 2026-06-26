import java.util.*;
public class IteratorExample{
    public static void main(String args[]){
        List<Integer> nums=new ArrayList<>();
        nums.add(12);

        nums.add(122);
        nums.add(121);
        nums.add(123);
        nums.add(126);
        nums.add(1211);
        Iterator<Integer> iterator1=nums.iterator();
        while(iterator1.hasNext()){
            int a=iterator1.next();
            System.out.println(a);
        }


    }
}