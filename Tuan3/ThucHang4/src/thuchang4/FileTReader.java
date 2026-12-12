package thuchang4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class FileTReader extends Thread {
    private String fileName;
    private JTextArea txtLog;

    public FileTReader(String fileName, JTextArea txtLog) {
        this.fileName = fileName;
        this.txtLog = txtLog;
    }

    private void appendLog(String message) {
        if (txtLog != null) {
            SwingUtilities.invokeLater(() -> txtLog.append(message + "\n"));
        }
    }

    @Override
    public void run() {
        appendLog("[" + getName() + "] Bắt đầu đọc file: " + fileName);

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                content.append(line).append("\n");
                Thread.sleep(50);
            }
            appendLog("[" + getName() + "] Nội dung file " + fileName + ":\n" + content.toString().trim() + "\n---");
        } catch (IOException | InterruptedException ex) {
            appendLog("[" + getName() + "] Lỗi khi đọc file " + fileName + ": " + ex.getMessage());
        }
    }
}