import java.util.*;
class AarrayList{
    public static void main(String args[]){
        List<Integer>nums=new ArrayList<Integer>();
        nums.add(10);
        nums.add(20);
        
System.out.println(nums.get(1));
System.out.println(nums.hashCode());
System.out.println(nums.lastIndexOf(nums));
System.out.println(nums.contains(12));
nums.clear();
System.out.println(nums);

        System.out.println(nums.isEmpty());

        nums.add(10);
        nums.add(20);
        Collection<String> copy=new ArrayList<String>();
        copy.add("MEGHANADH");
        String str[]=copy.toArray(new String[0]);
     System.out.println(str[0]);
        }
        
       

        






        
    }
