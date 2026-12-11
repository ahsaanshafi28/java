import java.util.Scanner; 
import mypack.Calculator; 
 
public class PackageDemo { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        Calculator calc = new Calculator(); 
 
        System.out.print("Enter two integers: "); 
        int x = sc.nextInt(); 
        int y = sc.nextInt(); 
 
        System.out.println("Sum (from mypack.Calculator): " + calc.add(x, y)); 
        System.out.println("Product (from mypack.Calculator): " + calc.multiply(x, y)); 
        sc.close(); 
    } 
} 