package thuchang4;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class FileTWrite extends Thread {
    private String fileName;
    private int count;
    private JTextArea txtLog;

    public FileTWrite(String fileName, int count, JTextArea txtLog) {
        this.fileName = fileName;
        this.count = count;
        this.txtLog = txtLog;
    }

    private void appendLog(String message) {
        if (txtLog != null) {
            SwingUtilities.invokeLater(() -> txtLog.append(message + "\n"));
        }
    }

    @Override
    public void run() {
        Random rand = new Random();
        appendLog("[" + getName() + "] Bắt đầu ghi file: " + fileName);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < count; i++) {
                int num = rand.nextInt(100); 
                bw.write(num + " ");
                sb.append(num).append(" ");
                
                Thread.sleep(50);
            }
            appendLog("[" + getName() + "] Hoàn tất " + fileName + " -> Dãy số: " + sb.toString().trim());
        } catch (IOException | InterruptedException ex) {
            appendLog("[" + getName() + "] Lỗi khi ghi " + fileName + ": " + ex.getMessage());
        }
    }
}