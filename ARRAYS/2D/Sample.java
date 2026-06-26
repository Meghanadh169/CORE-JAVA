/*     this explains about how the two dimentional array working */
import java.util.*;
class Sample{
    public static void main(String[] args){
       
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter the number of rows and columns");
        int n=obj.nextInt();
        int m=obj.nextInt();
         int[][] nums=new int[m][n];
        System.out.println("Enter the elements of the array");
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                nums[i][j]=obj.nextInt();
            }
        }
        System.out.println("The elements in the array are");

        for(int a[]:nums){
            for(int b:a){
                System.out.print(b+" ");
            }
            System.out.println();
        }
    }
}