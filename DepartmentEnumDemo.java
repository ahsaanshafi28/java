import java.util.Scanner; 
 
enum Department { 
    CSE, ISE, ECE, MECH 
} 
 
public class DepartmentEnumDemo { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Available Departments: "); 
        for (Department d : Department.values()) { 
            System.out.print(d + " "); 
        } 
        System.out.println(); 
 
        System.out.print("Enter department name: "); 
        String input = sc.nextLine().trim().toUpperCase(); 
 
        try { 
            Department selected = Department.valueOf(input); 
            System.out.println("Selected Department: " + selected); 
            System.out.println("Ordinal Position: " + selected.ordinal()); 
        } catch (IllegalArgumentException e) { 
            System.out.println("Invalid department! Please enter one of: CSE, ISE, ECE, MECH."); 
        } 
        sc.close(); 
    } 
} 