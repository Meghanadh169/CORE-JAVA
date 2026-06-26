import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        Stack<String> myStack = new Stack<>();

        // Push elements onto the stack
        myStack.push("Apple");
        myStack.push("Banana");
        myStack.push("Cherry");

        System.out.println("Stack: " + myStack); // Output: Stack: [Apple, Banana, Cherry]

        // Peek at the top element
        System.out.println("Top element: " + myStack.peek()); // Output: Top element: Cherry

        // Pop elements from the stack
        System.out.println("Popped element: " + myStack.pop()); // Output: Popped element: Cherry
        System.out.println("Stack after pop: " + myStack); // Output: Stack after pop: [Apple, Banana]

        // Check if the stack is empty
        System.out.println("Is stack empty? " + myStack.empty()); // Output: Is stack empty? false
    }
}