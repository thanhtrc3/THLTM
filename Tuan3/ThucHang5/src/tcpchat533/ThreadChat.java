package tcpchat533;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

/**
 * Luồng lắng nghe tin nhắn chat trên cổng 1234 và hiển thị lên form.
 */
public class ThreadChat implements Runnable {
    public static final int PORT = 1234; //để chạy máy thứ 2 thì phải đổi port
    private Scanner in = null;
    private Socket socket = null;
    public frmClient chat = null;
    private ServerSocket server = null;

    /**
     * Mở cổng PORT để nhận tin nhắn và khởi động luồng lắng nghe.
     */
    public ThreadChat() {
        try {
            server = new ServerSocket(PORT);
        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Không mở được cổng " + PORT + "!\n"
                    + "Có thể đang có chương trình khác (hoặc một cửa sổ chat khác) dùng cổng này.\n"
                    + e.getMessage(),
                    "Lỗi", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        new Thread(this).start();
    }

    /**
     * Chờ kết nối, đọc một tin nhắn rồi hiển thị lên vùng chat.
     */
    @Override
    public void run() {
        try {
            while (true) {
                socket = server.accept();
                in = new Scanner(socket.getInputStream());
                String chuoi = in.nextLine().trim();
                chat.hienThi(chuoi + "\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                socket.close();
            } catch (Exception e) {
            }
        }
    }
}
