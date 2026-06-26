/*  When you pass a primitive data type (like int, char, boolean, float, etc.)
 to a method, a copy of the value is passed. Any modifications
  made to this parameter inside the method will not affect the original
   variable in the calling scope. */
   public class CallByValueExample {
    public static void main(String[] args) {
        int x = 10;
        System.out.println("Before method call: x = " + x); // Output: 10
        modifyPrimitive(x);
        System.out.println("After method call: x = " + x);  // Output: 10 (unchanged)
    }

    public static void modifyPrimitive(int num) {
        num = num + 5; // Modifies the local copy of 'num'
        System.out.println("Inside method: num = " + num); // Output: 15
    }
}
/* C:\MeghanadhFiles\CORE JAVA\PARAMETER PASSINGS>java CallByValueExample.java 
Before method call: x = 10
Inside method: num = 15
After method call: x = 10 */