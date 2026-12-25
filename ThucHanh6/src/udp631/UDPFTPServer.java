package udp631;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Bài tập làm thêm 6.3.1 - Server minh họa giao thức FTP nhận tập tin qua UDP Socket.
 */
public class UDPFTPServer {

    public static final int PORT = 2345;
    private static final int BUFFER_SIZE = 65507;

    private final int port;
    private final Path saveDir;
    private DatagramSocket socket;

    public UDPFTPServer() {
        this(PORT, Paths.get("received_files"));
    }

    public UDPFTPServer(int port, Path saveDir) {
        this.port = port;
        this.saveDir = saveDir;
        try {
            Files.createDirectories(this.saveDir);
            this.socket = new DatagramSocket(this.port);
        } catch (IOException e) {
            throw new IllegalStateException("Không thể khởi tạo UDPFTPServer trên port " + this.port, e);
        }
    }

    public void action() {
        System.out.println("UDPFTPServer 6.3.1 listening on port " + port + ", saving to: " + saveDir.toAbsolutePath());
        FileOutputStream fos = null;
        int expectedSeq = 0;
        String currentFileName = null;

        try {
            byte[] buffer = new byte[BUFFER_SIZE];
            while (!socket.isClosed()) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);
                InetAddress clientAddr = packet.getAddress();
                int clientPort = packet.getPort();

                String header = readHeader(packet);
                if (header.startsWith("START:")) {
                    if (fos != null) {
                        fos.close();
                        fos = null;
                    }
                    String[] parts = header.split(":", 3);
                    if (parts.length < 2) {
                        sendText("ERR:Invalid START", clientAddr, clientPort);
                        continue;
                    }
                    // Strip directory components to prevent path traversal from untrusted filenames.
                    currentFileName = Paths.get(parts[1]).getFileName().toString();
                    Path outPath = saveDir.resolve(currentFileName);
                    fos = new FileOutputStream(outPath.toFile());
                    expectedSeq = 0;
                    System.out.println("Receiving file: " + currentFileName + " from " + clientAddr + ":" + clientPort);
                    sendText("OK", clientAddr, clientPort);
                } else if (header.startsWith("DATA:")) {
                    if (fos == null) {
                        sendText("ERR:No active transfer", clientAddr, clientPort);
                        continue;
                    }
                    try (DataInputStream dis = new DataInputStream(
                            new ByteArrayInputStream(packet.getData(), packet.getOffset(), packet.getLength()))) {
                        byte[] prefix = new byte[5];
                        dis.readFully(prefix); // "DATA:"
                        int seq = dis.readInt();
                        int dataLen = dis.readInt();
                        if (seq == expectedSeq && dataLen >= 0 && dataLen <= dis.available()) {
                            byte[] chunk = new byte[dataLen];
                            dis.readFully(chunk);
                            fos.write(chunk);
                            expectedSeq++;
                        }
                        sendText("ACK:" + seq, clientAddr, clientPort);
                    }
                } else if (header.startsWith("END:")) {
                    if (fos != null) {
                        fos.flush();
                        fos.close();
                        fos = null;
                        System.out.println("Saved file successfully: " + currentFileName + " (" + expectedSeq + " chunks)");
                    }
                    sendText("DONE", clientAddr, clientPort);
                } else {
                    sendText("ERR:Unknown command", clientAddr, clientPort);
                }
            }
        } catch (IOException e) {
            if (!socket.isClosed()) {
                e.printStackTrace();
            }
        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException ignored) {
                }
            }
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        }
    }

    private String readHeader(DatagramPacket packet) {
        int len = Math.min(packet.getLength(), 5);
        String prefix = new String(packet.getData(), packet.getOffset(), len, StandardCharsets.UTF_8);
        if (prefix.equals("DATA:")) {
            return "DATA:";
        }
        return new String(packet.getData(), packet.getOffset(), packet.getLength(), StandardCharsets.UTF_8).trim();
    }

    private void sendText(String msg, InetAddress addr, int clientPort) throws IOException {
        byte[] data = msg.getBytes(StandardCharsets.UTF_8);
        socket.send(new DatagramPacket(data, data.length, addr, clientPort));
    }

    public void close() {
        if (socket != null && !socket.isClosed()) {
            socket.close();
        }
    }

    public static void main(String[] args) {
        new UDPFTPServer().action();
    }
}
