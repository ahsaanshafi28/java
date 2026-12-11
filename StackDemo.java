import java.util.Scanner; 
 
class Stack { 
    private static final int MAX = 10; 
    private int[] items; 
    private int top; 
 
    public Stack() { 
        items = new int[MAX]; 
        top = -1; 
    } 
 
    public void push(int val) { 
        if (top == MAX - 1) { 
            System.out.println("Stack Overflow! Cannot push " + val + " (Max capacity 10 reached)."); 
            return; 
        } 
        items[++top] = val; 
        System.out.println("Pushed: " + val); 
    } 
 
    public int pop() { 
        if (top == -1) { 
            System.out.println("Stack Underflow! Stack is empty."); 
            return -1; 
        } 
        int removed = items[top--]; 
        System.out.println("Popped: " + removed); 
        return removed; 
    } 
 
    public void display() { 
        if (top == -1) { 
            System.out.println("Stack is empty."); 
            return; 
        } 
        System.out.print("Stack (top -> bottom): "); 
        for (int i = top; i >= 0; i--) { 
            System.out.print(items[i] + " "); 
        } 
        System.out.println(); 
    } 
} 
 
public class StackDemo { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        Stack st = new Stack(); 
        int choice, val; 
 
        do { 
            System.out.println("\n1. Push  2. Pop  3. Display  4. Exit"); 
            System.out.print("Enter choice: "); 
            choice = sc.nextInt(); 
 
            switch (choice) { 
                case 1: 
                    System.out.print("Enter integer: "); 
                    val = sc.nextInt(); 
                    st.push(val); 
                    break; 
                case 2: 
                    st.pop(); 
                    break; 
                case 3: 
                    st.display(); 
                    break; 
                case 4: 
                    System.out.println("Exiting..."); 
                    break; 
                default: 
                    System.out.println("Invalid choice."); 
            } 
        } while (choice != 4); 
        sc.close(); 
    } 
} 

