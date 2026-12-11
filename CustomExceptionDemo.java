import java.util.Scanner; 
 
class DivisionByZeroException extends Exception { 
    public DivisionByZeroException(String message) { 
        super(message); 
    } 
} 
 
public class CustomExceptionDemo { 
    public static double divide(int a, int b) throws DivisionByZeroException { 
        if (b == 0) { 
            throw new DivisionByZeroException("Custom Error: Denominator cannot be zero!"); 
        } 
        return (double) a / b; 
    } 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter numerator and denominator: "); 
        int num = sc.nextInt(); 
        int den = sc.nextInt(); 
 
        try { 
            double result = divide(num, den); 
            System.out.println("Division Result: " + result); 
        } catch (DivisionByZeroException e) { 
            System.out.println("Caught Exception -> " + e.getMessage()); 
        } finally { 
            System.out.println("Finally block executed: Division attempt completed."); 
            sc.close(); 
        } 
    } 
} 