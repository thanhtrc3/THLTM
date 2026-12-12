package thuchang4;

import java.awt.Color;
import java.io.*;
import java.util.Random;
import javax.swing.*;

public class SharedFile {
    private String fileName;
    private boolean isWritten = false;
    private JTextArea txtLog;
    private JProgressBar pbWriter, pbReader;
    private JLabel lblWriterStatus, lblReaderStatus;

    public SharedFile(String fileName, JTextArea txtLog,
                      JProgressBar pbWriter, JProgressBar pbReader,
                      JLabel lblWriterStatus, JLabel lblReaderStatus) {
        this.fileName = fileName;
        this.txtLog = txtLog;
        this.pbWriter = pbWriter;
        this.pbReader = pbReader;
        this.lblWriterStatus = lblWriterStatus;
        this.lblReaderStatus = lblReaderStatus;
    }

    private void appendLog(String msg) {
        SwingUtilities.invokeLater(() -> txtLog.append(msg + "\n"));
    }

    private void updateStatus(JLabel lbl, String text, Color color) {
        SwingUtilities.invokeLater(() -> {
            lbl.setText(text);
            lbl.setForeground(color);
        });
    }

    private void updateProgress(JProgressBar pb, int value) {
        SwingUtilities.invokeLater(() -> pb.setValue(value));
    }

    public synchronized void writeDataSync(int count) {
        executeWrite(count);
        isWritten = true;
        appendLog("[Writer] Nhả khóa -> Đánh thức Reader!\n");
        notifyAll();
    }

    public synchronized void readDataSync() {
        appendLog("[Reader] Muốn đọc file: " + fileName);
        while (!isWritten) {
            try {
                updateStatus(lblReaderStatus, "Reader: Đang chờ khóa (wait)...", new Color(204, 102, 0));
                appendLog("[Reader] File chưa ghi xong -> Tạm dừng chờ...");
                wait();
            } catch (InterruptedException ex) {
                appendLog("[Reader] Lỗi: " + ex.getMessage());
            }
        }
        executeRead();
    }

    public void writeDataNoSync(int count) {
        executeWrite(count);
    }

    public void readDataNoSync() {
        appendLog("[Reader] Đọc NGAY LẬP TỨC (Không chờ Writer)...");
        executeRead();
    }

    private void executeWrite(int count) {
        Random rand = new Random();
        updateStatus(lblWriterStatus, "Writer: Đang ghi dữ liệu...", Color.BLUE);
        appendLog("[Writer] Bắt đầu ghi " + count + " số vào " + fileName);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            StringBuilder sb = new StringBuilder();
            for (int i = 1; i <= count; i++) {
                int num = rand.nextInt(100);
                bw.write(num + " ");
                sb.append(num).append(" ");
                
                // Cập nhật thanh tiến trình
                int percent = (i * 100) / count;
                updateProgress(pbWriter, percent);
                Thread.sleep(200); // Làm chậm để dễ quan sát thanh tiến trình
            }
            updateStatus(lblWriterStatus, "Writer: Hoàn tất (100%)", new Color(0, 153, 51));
            appendLog("[Writer] Ghi xong: " + sb.toString().trim());
        } catch (IOException | InterruptedException ex) {
            updateStatus(lblWriterStatus, "Writer: Lỗi!", Color.RED);
            appendLog("[Writer] Lỗi: " + ex.getMessage());
        }
    }

    private void executeRead() {
        updateStatus(lblReaderStatus, "Reader: Đang đọc dữ liệu...", Color.BLUE);
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            // Mô phỏng tiến trình đọc để thanh ProgressBar chạy mượt
            for (int i = 20; i <= 100; i += 20) {
                updateProgress(pbReader, i);
                Thread.sleep(100);
            }
            String line = br.readLine();
            if (line == null || line.trim().isEmpty()) {
                updateStatus(lblReaderStatus, "Reader: LỖI - File rỗng (do đọc quá sớm)!", Color.RED);
                appendLog("[Reader] KẾT QUẢ: null (Writer chưa kịp ghi xong!)");
            } else {
                updateStatus(lblReaderStatus, "Reader: Đọc thành công (100%)", new Color(0, 153, 51));
                appendLog("[Reader] KẾT QUẢ ĐỌC: " + line.trim());
            }
        } catch (IOException | InterruptedException ex) {
            updateStatus(lblReaderStatus, "Reader: Lỗi đọc file!", Color.RED);
            appendLog("[Reader] Lỗi: " + ex.getMessage());
        }
    }
}