import java.util.Scanner; 
 
class Student { 
    private String usn; 
    private String name; 
    private String branch; 
    private String phone; 
 
    public Student(String usn, String name, String branch, String phone) { 
        this.usn = usn; 
        this.name = name; 
        this.branch = branch; 
        this.phone = phone; 
    } 
 
    public void display() { 
        System.out.printf("%-15s %-22s %-12s %-15s%n", usn, name, branch, phone); 
    } 
} 
 
public class StudentDemo { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter number of students (N): "); 
        int n = sc.nextInt(); 
        sc.nextLine(); 
 
        Student[] students = new Student[n]; 
 
        for (int i = 0; i < n; i++) { 
            System.out.println("\nEnter details for Student " + (i + 1) + ":"); 
            System.out.print("USN: "); 
            String usn = sc.nextLine(); 
            System.out.print("Name: "); 
            String name = sc.nextLine(); 
            System.out.print("Branch: "); 
            String branch = sc.nextLine(); 
            System.out.print("Phone: "); 
            String phone = sc.nextLine(); 
 
            students[i] = new Student(usn, name, branch, phone); 
        } 
 
        System.out.println("\n--------------------------------------------------------------------"); 
        System.out.printf("%-15s %-22s %-12s %-15s%n", "USN", "Name", "Branch", "Phone"); 
        System.out.println("-------------------------------------------------------------------"); 
        for (int i = 0; i < n; i++) { 
            students[i].display(); 
        } 
        sc.close(); 
    } 
}
