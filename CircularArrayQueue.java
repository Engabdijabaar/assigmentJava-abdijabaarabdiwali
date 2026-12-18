package AssamentNetwork;


public class CircularArrayQueue {

    private Packet[] queue;
    private int front;
    private int count;
    private int nextID;

    // Constructor
    public CircularArrayQueue() {
        queue = new Packet[4];
        front = 0;
        count = 0;
        nextID = 101;
    }

    // Validate IPv4
    private boolean isValidIP(String ip) {
        String[] parts = ip.split("\\.", -1);

        if (parts.length != 4) return false;

        for (String part : parts) {
            try {
                int n = Integer.parseInt(part);
                if (n < 0 || n > 255) return false;
            } catch (NumberFormatException e) {
                return false;
            }
        }
        return true;
    }

    // Validate protocol
    private boolean isValidProtocol(String protocol) {
        return protocol.equalsIgnoreCase("TCP")
                || protocol.equalsIgnoreCase("UDP")
                || protocol.equalsIgnoreCase("ICMP");
    }

    // Check empty
    public boolean isEmpty() {
        return count == 0;
    }

    // Check full
    public boolean isFull() {
        return count == queue.length;
    }

    // Return size
    public int size() {
        return count;
    }

    // Return capacity
    public int capacity() {
        return queue.length;
    }

    // Return rear index
    public int rearIndex() {
        if (isEmpty()) return -1;
        return (front + count - 1) % queue.length;
    }

    // Expand capacity
    public void expandCapacity() {

        Packet[] newQueue = new Packet[queue.length * 2];

        for (int i = 0; i < count; i++) {
            newQueue[i] =
                    queue[(front + i) % queue.length];
        }

        queue = newQueue;
        front = 0;

        System.out.println("Capacity: " + queue.length);
    }

    // Enqueue
    public void enqueue(String sourceIP,
                        String destinationIP,
                        String protocol) {

        if (!isValidIP(sourceIP) ||
                !isValidIP(destinationIP)) {
            System.out.println("Invalid IP address!");
            return;
        }

        if (!isValidProtocol(protocol)) {
            System.out.println("Invalid protocol!");
            return;
        }

        if (isFull()) {
            expandCapacity();
        }

        String id = "P" + nextID++;

        Packet packet = new Packet(
                id, sourceIP, destinationIP,
                protocol.toUpperCase()
        );

        int rear = (front + count) % queue.length;

        queue[rear] = packet;
        count++;

        System.out.println("Enqueued: " + id);
    }

    // Dequeue
    public Packet dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return null;
        }

        Packet removed = queue[front];

        queue[front] = null;
        front = (front + 1) % queue.length;
        count--;

        System.out.println("Dequeued: " + removed.packetID);

        return removed;
    }

    // Display all packets
    public void displayAll() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        for (int i = 0; i < count; i++) {
            int index = (front + i) % queue.length;
            System.out.println(queue[index]);
        }
    }
}
