public class DemoTryCatch {
    public static void main(String args[]){
        int i=10;
        int j=0;
        try{
        
            int z=i/j;
            System.out.println(z);
        }
        catch(Exception e ){
            System.out.println(e);
        }
        System.out.println(i);
        System.out.print(j);
    }
    
}
