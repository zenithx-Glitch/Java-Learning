import java.util.ArrayList;
import java.util.List;

public class MemoryAnalyzer {
    // A static list lives for the entire duration of the application lifecycle
    private static List<byte[]> heapHolder = new ArrayList<>();

    public static void main(String[] args) {
        // Task 1: Trigger the Stack Execution
        // Run this first to see how deep the stack goes before it breaks.
        triggerStackOverflow(0);

        // Task 2: Trigger the Heap Allocation
        // Run this second to watch the heap fill up.
        triggerHeapLeak();
    }

    private static void triggerStackOverflow(int depth) {
        // Print the depth every 1000 frames to see how fast the stack fills up
        if (depth % 1000 == 0) {
            System.out.println("Stack depth: " + depth);
        }
        // Recursive call with no termination condition forces new stack frames constantly
        triggerStackOverflow(depth + 1);
    }

    private static void triggerHeapLeak() {
        System.out.println("Allocating memory to the Heap...");
        while (true) {
            // Allocating 1MB blocks of data continuously
            byte[] block = new byte[1024 * 1024]; 
            // Storing the reference in a static list means the Garbage Collector CANNOT delete it
            heapHolder.add(block); 
            
            // Print free memory to observe the decline
            System.out.println("Free Memory: " + Runtime.getRuntime().freeMemory() / (1024 * 1024) + " MB");
            
            try { Thread.sleep(50); } catch (InterruptedException e) {}
        }
    }
}