import java.util.Scanner; 
 
public class MatrixAddition { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter the order N of the matrices: "); 
        int n = sc.nextInt(); 
 
        if (n <= 0) { 
            System.out.println("Invalid order. N must be greater than 0."); 
            sc.close(); 
            return; 
        } 
 
        int[][] a = new int[n][n]; 
        int[][] b = new int[n][n]; 
        int[][] sum = new int[n][n]; 
 
        System.out.println("Enter elements of Matrix A (" + n + "x" + n + "):"); 
        for (int i = 0; i < n; i++) { 
            for (int j = 0; j < n; j++) { 
                a[i][j] = sc.nextInt(); 
            } 
        } 
 
        System.out.println("Enter elements of Matrix B (" + n + "x" + n + "):"); 
        for (int i = 0; i < n; i++) { 
            for (int j = 0; j < n; j++) { 
                b[i][j] = sc.nextInt(); 
            } 
        } 
 
        for (int i = 0; i < n; i++) { 
            for (int j = 0; j < n; j++) { 
                sum[i][j] = a[i][j] + b[i][j]; 
            } 
        } 
 
        System.out.println("Resultant Matrix (A + B):"); 
        for (int i = 0; i < n; i++) { 
            for (int j = 0; j < n; j++) { 
                System.out.print(sum[i][j] + "\t"); 
            } 
            System.out.println(); 
        } 
        sc.close(); 
    }
}
   