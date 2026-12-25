package udp621;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Bài thực hành 6.2.1 - UDP Server chuyển chuỗi nhận được thành chữ in hoa (hỗ trợ đa luồng).
 */
public class UDPServer {

    public static final int PORT = 1234;
    private static final int BUFFER_SIZE = 65507;

    private final int port;
    private DatagramSocket socket = null;

    public UDPServer() {
        this(PORT);
    }

    public UDPServer(int port) {
        this.port = port;
        try {
            socket = new DatagramSocket(this.port);
        } catch (Exception e) {
            throw new IllegalStateException("Không thể mở UDP port " + this.port, e);
        }
    }

    public void action() {
        ExecutorService pool = Executors.newCachedThreadPool();
        try {
            System.out.println("UDPServer 6.2.1 is listening on port " + port + "...");
            while (!socket.isClosed()) {
                DatagramPacket packet = receive();
                InetAddress host = packet.getAddress();
                int clientPort = packet.getPort();
                String chuoi = new String(packet.getData(), packet.getOffset(),
                        packet.getLength(), StandardCharsets.UTF_8).trim();
                if (!chuoi.isEmpty()) {
                    pool.submit(() -> {
                        try {
                            String result = chuoi.toUpperCase();
                            send(result, host, clientPort);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    });
                }
            }
        } catch (IOException e) {
            if (!socket.isClosed()) {
                e.printStackTrace();
            }
        } finally {
            pool.shutdown();
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        }
    }

    private void send(String chuoi, InetAddress host, int clientPort) throws IOException {
        byte[] buffer = chuoi.getBytes(StandardCharsets.UTF_8);
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length, host, clientPort);
        synchronized (socket) {
            socket.send(packet);
        }
    }

    private DatagramPacket receive() throws IOException {
        byte[] buffer = new byte[BUFFER_SIZE];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);
        return packet;
    }

    public void close() {
        if (socket != null && !socket.isClosed()) {
            socket.close();
        }
    }

    public static void main(String[] args) {
        new UDPServer().action();
    }
}
