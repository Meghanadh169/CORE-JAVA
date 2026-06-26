/*        liner  search form */
//time complexity big(n)

import java.util.*;
public class ArraySearching {
    public static void main(String args[]) {
        int arr[] = { 10, 20, 30, 40, 50 };
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the element to search:");
        int key = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Element found in the array");
        } else {
            System.out.println("Element not found in the array");
        }
        sc.close();
    }

}
