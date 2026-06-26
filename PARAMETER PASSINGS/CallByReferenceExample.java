/*When you pass an object to a method, a copy of the reference to that object is passed
. This means that both the original variable and the method parameter now point to the same
 object in memory.
 */

 public class CallByReferenceExample {
    public static void main(String[] args) {
        MyObject obj = new MyObject(10);
        System.out.println("Before method call: obj.value = " + obj.value); // Output: 10
        modifyObject(obj);
        System.out.println("After method call: obj.value = " + obj.value);  // Output: 15 (changed)

        // Demonstrating reassigning the reference
        MyObject anotherObj = new MyObject(20);
        System.out.println("Before reassigning: anotherObj.value = " + anotherObj.value); // Output: 20
        reassignReference(anotherObj);
        System.out.println("After reassigning: anotherObj.value = " + anotherObj.value); // Output: 20 (unchanged)
    }

    public static void modifyObject(MyObject o) {
        o.value = o.value + 5; // Modifies the state of the object pointed to by 'o'
        System.out.println("Inside modifyObject: o.value = " + o.value); // Output: 15
    }

    public static void reassignReference(MyObject o) {
        o = new MyObject(30); // 'o' now points to a new object, but the original 'anotherObj' is unaffected
        System.out.println("Inside reassignReference: o.value = " + o.value); // Output: 30
    }
}

class MyObject {
    int value;
    public MyObject(int value) {
        this.value = value;
    }
}






/* C:\MeghanadhFiles\CORE JAVA\PARAMETER PASSINGS>java CallByReferenceExample.java 
Before method call: obj.value = 10
Inside modifyObject: o.value = 15
After method call: obj.value = 15
Before reassigning: anotherObj.value = 20
Inside reassignReference: o.value = 30
After reassigning: anotherObj.value = 20 */
