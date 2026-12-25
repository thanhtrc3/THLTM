package udp623;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * Bài thực hành 6.2.3 - Khởi chạy giao diện Chat và lắng nghe gói tin UDP trên cổng Chat.PORT.
 */
public class Main {

    public static void main(String[] args) {
        Chat app = new Chat();
        SwingUtilities.invokeLater(() -> app.setVisible(true));

        try (DatagramSocket socket = new DatagramSocket(Chat.PORT)) {
            byte[] buffer = new byte[1024];
            boolean ktFinish = false;
            while (!ktFinish) {
                DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
                socket.receive(receivePacket);
                String stReceive = new String(receivePacket.getData(), receivePacket.getOffset(),
                        receivePacket.getLength(), StandardCharsets.UTF_8).trim();
                app.appendChat("Nhận : ", stReceive);
                if (stReceive.equalsIgnoreCase("end")) {
                    ktFinish = true;
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Lỗi nhận dữ liệu: " + ex.getMessage());
        }
    }
}
