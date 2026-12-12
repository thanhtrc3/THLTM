package ftpserver536;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import javax.swing.JOptionPane;

/**
 * Server FTP mô phỏng: đăng nhập, xem thư mục, upload và download.
 * Mỗi thời điểm chỉ phục vụ một client.
 */
public class Main {

    // khai báo các hằng trong giao thức giao tiếp
    public static final int DANGNHAP = 1;
    public static final int KHONGLENH = 0;
    public static final int DANGNHAPKHONGTHANHCONG = 0;
    public static final int DANGNHAPTHANHCONG = 1;
    public static final int THOAT = 2;
    public static final int UPLOAD = 3;
    public static final int DOWNLOAD = 4;

    // FTP thật dùng cổng 20/21, ở đây dùng cổng 10000 cho dễ nhớ
    public static final int PORT = 10000;

    /**
     * Đổi chuỗi lệnh nhận từ client thành mã lệnh.
     *
     * @param cmd chuỗi lệnh client gửi lên
     * @return mã lệnh tương ứng, KHONGLENH nếu không hiểu
     */
    public static int laLenh(String cmd) {
        if (cmd.equals("DANGNHAP")) {
            return DANGNHAP;
        }
        if (cmd.equals("UPLOAD")) {
            return UPLOAD;
        }
        if (cmd.equals("DOWNLOAD")) {
            return DOWNLOAD;
        }
        return KHONGLENH;
    }

    /**
     * Chạy server: mở cổng PORT và lần lượt phục vụ từng client.
     *
     * @param args tham số dòng lệnh, không sử dụng
     */
    public static void main(String[] args) {
        // giả sử có user, pass, path (sinh viên tự tạo bằng chương trình quản lý user)
        String userA = "tu";
        String passA = "tu";
        // shortcut: dùng thư mục con trong user.home thay cho "C:/" của slide,
        // vì Windows chặn ghi thẳng vào ổ C:. Đổi lại "C:/" nếu chạy bằng quyền admin.
        String path = System.getProperty("user.home") + "/ftp_server";
        new File(path).mkdirs();

        try (ServerSocket s = new ServerSocket(PORT)) {
            System.out.println("FTP server dang chay o cong " + PORT);
            System.out.println("Thu muc server: " + path);
            while (true) {
                Socket new_s = s.accept();
                System.out.println("Client ket noi: " + new_s.getInetAddress());
                boolean lap = true;
                PrintWriter pw = new PrintWriter(new_s.getOutputStream(), true);
                InputStream in = new_s.getInputStream();
                try {
                    // nhận lệnh giao tiếp từ client
                    while (lap) {
                        String cmd = docDong(in);
                        if (cmd == null) {
                            break;
                        }
                        System.out.println("Nhan lenh: " + cmd);
                        switch (laLenh(cmd)) {
                            case DANGNHAP: {
                                String user = docDong(in);
                                String pass = docDong(in);
                                if (userA.equals(user) && passA.equals(pass)) {
                                    pw.println(DANGNHAPTHANHCONG);
                                    // mô tả thư mục lên gửi cho client
                                    traThuMucClient(path, pw);
                                } else {
                                    // gửi về không đúng user/pass
                                    pw.println(DANGNHAPKHONGTHANHCONG);
                                }
                                break;
                            }
                            case UPLOAD: {
                                String fileName = docDong(in);
                                String path2 = noiDuongDan(path, fileName);
                                System.out.println("Nhan tep: " + path2);
                                byte[] duLieu = docByte(in);
                                try (FileOutputStream fos = new FileOutputStream(path2)) {
                                    fos.write(duLieu);
                                }
                                pw.println("DANHAN");
                                // cập nhật lại danh sách tệp trong thư mục server
                                traThuMucClient(path, pw);
                                break;
                            }
                            case DOWNLOAD: {
                                String fileNameD = docDong(in);
                                String cpath = noiDuongDan(path, fileNameD);
                                System.out.println("Gui tep: " + cpath);
                                byte[] duLieu = Files.readAllBytes(new File(cpath).toPath());
                                new_s.getOutputStream().write(duLieu);
                                new_s.getOutputStream().flush();
                                // chờ client xác nhận đã nhận xong
                                String cmdRequest = docDong(in);
                                if ("DANHAN".equals(cmdRequest)) {
                                    System.out.println("Da gui tep thanh cong");
                                } else {
                                    System.out.println("Gui tep that bai");
                                }
                                break;
                            }
                            case THOAT:
                                lap = false;
                                break;
                            default:
                                break;
                        }
                    }
                } finally {
                    new_s.close();
                }
            }
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    /**
     * Gửi danh sách tệp của thư mục server cho client.
     *
     * @param path thư mục cần liệt kê
     * @param out luồng gửi về client
     */
    static void traThuMucClient(String path, PrintWriter out) {
        File dir = new File(path);
        File[] dsFile = dir.listFiles();
        if (dsFile == null) {
            JOptionPane.showMessageDialog(null, "Đường dẫn không đúng hay không phải thư mục");
            out.println(0);
            return;
        }
        out.println(dsFile.length);
        for (File file : dsFile) {
            out.println(file.getName());
        }
    }

    /**
     * Nối thư mục với tên tệp, tránh lặp dấu "/".
     *
     * @param thuMuc thư mục
     * @param tenTep tên tệp
     * @return đường dẫn đầy đủ
     */
    static String noiDuongDan(String thuMuc, String tenTep) {
        if (thuMuc.endsWith("/") || thuMuc.endsWith("\\")) {
            return thuMuc + tenTep;
        }
        return thuMuc + "/" + tenTep;
    }

    /**
     * Đọc một dòng từ socket theo từng byte.
     * Không dùng Scanner vì Scanner đọc lấn sang phần dữ liệu tệp phía sau.
     *
     * @param in luồng nhận
     * @return dòng đã đọc, null nếu client đóng kết nối
     * @throws IOException nếu lỗi đọc
     */
    static String docDong(InputStream in) throws IOException {
        StringBuilder sb = new StringBuilder();
        int c;
        while ((c = in.read()) != -1 && c != '\n') {
            if (c != '\r') {
                sb.append((char) c);
            }
        }
        if (c == -1 && sb.length() == 0) {
            return null;
        }
        return sb.toString();
    }

    /**
     * Đọc toàn bộ dữ liệu tệp client vừa gửi.
     * Chờ tối đa 2 giây để byte đầu tiên tới, sau đó đọc hết những gì đang có.
     *
     * @param in luồng nhận
     * @return dữ liệu tệp
     * @throws IOException nếu lỗi đọc
     */
    static byte[] docByte(InputStream in) throws IOException {
        if (!choByte(in, 2000)) {
            return new byte[0];
        }
        ByteArrayOutputStream bo = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        while (true) {
            int co = in.available();
            if (co <= 0) {
                // hết dữ liệu: chờ thêm 200ms, không có nữa thì kết thúc
                if (!choByte(in, 200)) {
                    break;
                }
            } else {
                int n = in.read(buf, 0, Math.min(co, buf.length));
                bo.write(buf, 0, n);
            }
        }
        return bo.toByteArray();
    }

    /**
     * Chờ đến khi có ít nhất một byte trong luồng.
     *
     * @param in luồng nhận
     * @param soMs thời gian chờ tối đa, tính bằng mili giây
     * @return true nếu đã có dữ liệu
     * @throws IOException nếu lỗi đọc
     */
    static boolean choByte(InputStream in, int soMs) throws IOException {
        long han = System.currentTimeMillis() + soMs;
        while (System.currentTimeMillis() < han) {
            if (in.available() > 0) {
                return true;
            }
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return in.available() > 0;
    }
}
