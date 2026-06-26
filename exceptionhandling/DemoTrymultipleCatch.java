public class DemoTrymultipleCatch {
    public static void main(String[] args) {
        
    
    int i=5;
    int j=0;
    int[] nums=new int[5];
    try{
        
       int z=i/j;
      
       System.out.println(nums[5]);
        System.out.println(nums[0]);

       }
    catch(ArithmeticException e){
        
       System.out.print(e);
   }
   catch(NullPointerException e){
    System.out.println(e);
   }
   catch(Exception e){
    System.out.println("somethingwent wrong");
   }
   

}  
}
