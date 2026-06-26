/* this explains about how the array elements in java traversal            */

import java.util.*;
class ArrayTraversal{
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};
        //traversing array using for loop
        System.out.println("Traversing array using for loop");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        //traversing array using for-each loop
        System.out.println("Traversing array using for-each loop");
        for(int i:arr){
            System.out.println(i);
        }
        //traversing array using while loop
        System.out.println("Traversing array using while loop");
        int j=0;
        while(j<arr.length){
            System.out.println(arr[j]);
            j++;
        }
        //traversing array using do-while loop
        System.out.println("Traversing array using do-while loop");
        int k=0;
        do{
            System.out.println(arr[k]);
            k++;
        }while(k<arr.length);
    }
}
