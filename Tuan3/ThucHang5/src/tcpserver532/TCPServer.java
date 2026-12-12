package tcpserver532;

import java.net.ServerSocket;
import java.net.Socket;

/**
 * Server TCP đa luồng: mỗi client được phục vụ bởi một ServerThread riêng.
 */
public class TCPServer {
    static final int PORT = 1234;
    private ServerSocket server = null;

    /**
     * Mở cổng PORT và chờ client kết nối.
     */
    public TCPServer() {
        try {
            server = new ServerSocket(PORT);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Vòng lặp chấp nhận client và tạo luồng mới cho từng client.
     */
    public void action() {
        Socket socket = null;
        int i = 0;
        System.out.println("Server listening...");
        try {
            while ((socket = server.accept()) != null) {
                new ServerThread(socket, "Client#" + i);
                System.out.printf("Thread for Client#%d generating...%n", i++);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Khởi động server.
     *
     * @param args tham số dòng lệnh, không được sử dụng
     */
    public static void main(String[] args) {
        new TCPServer().action();
    }
}
