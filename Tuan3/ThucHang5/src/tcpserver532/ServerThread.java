package tcpserver532;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

/**
 * Luồng phục vụ một client: nhận chuỗi dạng "a + b" và trả về kết quả.
 */
public class ServerThread implements Runnable {
    private Scanner in = null;
    private PrintWriter out = null;
    private Socket socket;
    private String name;

    /**
     * Tạo luồng phục vụ client và khởi động luồng ngay.
     *
     * @param socket kết nối tới client
     * @param name tên của client, dùng để ghi log
     * @throws IOException nếu không lấy được luồng vào/ra của socket
     */
    public ServerThread(Socket socket, String name) throws IOException {
        this.socket = socket;
        this.name = name;
        this.in = new Scanner(this.socket.getInputStream());
        this.out = new PrintWriter(this.socket.getOutputStream(), true);
        new Thread(this).start();
    }

    /**
     * Nhận phép toán từ client, tính kết quả và gửi trả lại.
     * Kết thúc khi client ngắt kết nối.
     */
    @Override
    public void run() {
        try {
            while (true) {
                String chuoi = in.nextLine().trim();
                try {
                    Scanner sc = new Scanner(chuoi);
                    sc.useDelimiter(" ");
                    int so1 = sc.nextInt();
                    String pheptoan = sc.next();
                    int so2 = sc.nextInt();

                    if (pheptoan.equals("+")) {
                        out.println(so1 + so2);
                    } else if (pheptoan.equals("-")) {
                        out.println(so1 - so2);
                    } else if (pheptoan.equals("*")) {
                        out.println(so1 * so2);
                    } else if (pheptoan.equals("/")) {
                        if (so2 == 0) {
                            out.println("Không thể chia cho 0");
                        } else {
                            out.println((float) so1 / so2);
                        }
                    } else {
                        out.println("Phép toán không hợp lệ");
                    }
                } catch (Exception ex) {
                    out.println("Dữ liệu không hợp lệ");
                }
            }
        } catch (Exception e) {
            System.out.println(name + " has departed");
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
            }
        }
    }
}
