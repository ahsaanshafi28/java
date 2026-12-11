class MyThread extends Thread { 
    public MyThread(String name) { 
        super(name); 
        start(); 
    } 
 
    @Override 
    public void run() { 
        for (int i = 1; i <= 5; i++) { 
            System.out.println(getName() + " (Child Thread) -> Count: " + i); 
            try { 
                Thread.sleep(150); 
            } catch (InterruptedException e) { 
                System.out.println(getName() + " interrupted."); 
            } 
        } 
    } 
} 
 
public class ThreadConcurrencyDemo { 
    public static void main(String[] args) { 
        MyThread child = new MyThread("Worker-1"); 
 
        for (int i = 1; i <= 5; i++) { 
            System.out.println(Thread.currentThread().getName() + " (Main Thread)  -> Count: " + 
i); 
            try { 
                Thread.sleep(150); 
            } catch (InterruptedException e) { 
                System.out.println("Main thread interrupted."); 
            } 
        } 
 
        try { 
            child.join(); 
        } catch (InterruptedException e) { 
            System.out.println("Join interrupted."); 
} 
System.out.println("Both Main and Child threads finished execution."); 
} 
}