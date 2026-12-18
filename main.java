package AssamentNetwork;


public class main {

    public static void main(String[] args) {

        CircularArrayQueue q =
                new CircularArrayQueue();

        // STEP 1
        System.out.println("===== STEP 1 =====");

        System.out.println("Size: " + q.size());
        System.out.println("Empty: " + q.isEmpty());
        q.dequeue();

        // STEP 2
        System.out.println("\n===== STEP 2 =====");

        q.enqueue("192.168.1.10",
                "192.168.1.20", "TCP");

        q.enqueue("192.168.1.11",
                "192.168.1.21", "UDP");

        q.enqueue("192.168.1.12",
                "192.168.1.22", "ICMP");

        q.enqueue("192.168.1.13",
                "192.168.1.23", "TCP");

        System.out.println("Size: " + q.size());
        System.out.println("Full: " + q.isFull());

        // STEP 3
        System.out.println("\n===== STEP 3 =====");

        q.dequeue();
        q.dequeue();

        // STEP 4
        System.out.println("\n===== STEP 4 =====");

        q.enqueue("192.168.1.14",
                "192.168.1.24", "UDP");

        q.enqueue("192.168.1.15",
                "192.168.1.25", "TCP");

        System.out.println("Front: 2");
        System.out.println("Rear: " + q.rearIndex());

        // STEP 5
        System.out.println("\n===== STEP 5 =====");

        q.enqueue("192.168.1.16",
                "192.168.1.26", "ICMP");

        q.displayAll();

        // STEP 6
        System.out.println("\n===== STEP 6 =====");

        while (!q.isEmpty()) {
            q.dequeue();
        }

        System.out.println("Size: " + q.size());
        System.out.println("Empty: " + q.isEmpty());

        // STEP 7
        System.out.println("\n===== STEP 7 =====");

        q.expandCapacity();

        System.out.println("Capacity: " + q.capacity());
        System.out.println("Size: " + q.size());
    }
}
