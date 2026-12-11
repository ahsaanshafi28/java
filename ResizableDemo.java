import java.util.Scanner; 
 
interface Resizable { 
    void resizeWidth(int width); 
    void resizeHeight(int height); 
} 
 
class Rectangle implements Resizable { 
    private int width; 
    private int height; 
 
    public Rectangle(int width, int height) { 
        this.width = width; 
        this.height = height; 
    } 
 
    @Override 
    public void resizeWidth(int width) { 
        if (width > 0) { 
            this.width = width; 
        } else { 
            System.out.println("Invalid width; must be positive."); 
        } 
    } 
 
    @Override 
    public void resizeHeight(int height) { 
        if (height > 0) { 
            this.height = height; 
        } else { 
            System.out.println("Invalid height; must be positive."); 
        } 
    } 
 
    public void display() { 
        System.out.println("Rectangle [Width = " + width + ", Height = " + height + ", Area = " + 
(width * height) + "]"); 
    } 
} 
 
public class ResizableDemo { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter initial width and height: "); 
        int w = sc.nextInt(); 
        int h = sc.nextInt(); 
 
        Rectangle rect = new Rectangle(w, h); 
        System.out.print("Before resize: "); 
        rect.display(); 
 
        System.out.print("Enter new width and height: "); 
        int newW = sc.nextInt(); 
        int newH = sc.nextInt(); 
 
        Resizable r = rect; 
        r.resizeWidth(newW); 
        r.resizeHeight(newH); 
 
        System.out.print("After resize:  "); 
        rect.display(); 
        sc.close(); 
    } 
} 
