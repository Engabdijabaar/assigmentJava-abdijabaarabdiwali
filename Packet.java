package AssamentNetwork;


public class Packet {

    String packetID;
    String sourceIP;
    String destinationIP;
    String protocol;

    // Constructor
    public Packet(String packetID, String sourceIP,
                  String destinationIP, String protocol) {

        this.packetID = packetID;
        this.sourceIP = sourceIP;
        this.destinationIP = destinationIP;
        this.protocol = protocol;
    }

    // Display packet information
    public String toString() {

        return packetID +
                " | Source: " + sourceIP +
                " | Destination: " + destinationIP +
                " | Protocol: " + protocol;
    }
}
