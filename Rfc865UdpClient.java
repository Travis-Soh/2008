import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;

public class Rfc865UdpClient {
    public static void main(String[] argv) throws SocketException, UnknownHostException {
        // 1. Open UDP Socket
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("10.96.189.96"); // Your server IP

        byte[] buffer = new byte[512];

        try {
            // 2. Send UDP Request to Server
            String message = "Soh Hao Ming, SCS5, 10.96.183.216";
            buffer = message.getBytes();
            DatagramPacket request = new DatagramPacket(buffer, buffer.length, address, 17); // QOTD port 17
            socket.send(request);

            // 3. Receive UDP Reply from Server
            buffer = new byte[65535];
            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
            socket.receive(reply);
            String received = new String(reply.getData(), 0, reply.getLength());
            System.out.println(received);
        } catch (IOException e) {
            e.printStackTrace(); // It's better to print the exception for debugging
        }

        System.out.println("Closing Socket...");
        socket.close();
    }
}
