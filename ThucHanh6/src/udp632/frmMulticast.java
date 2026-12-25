package udp632;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.nio.charset.StandardCharsets;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * Bài tập làm thêm 6.3.2 - Gia nhập địa chỉ multicast, gửi và nhận thông điệp.
 */
public class frmMulticast extends javax.swing.JFrame {

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private MulticastSocket socket;
    private InetAddress group;
    private InetSocketAddress groupAddress;
    private int port;
    private volatile Thread receiverThread;

    public frmMulticast() {
        initComponents();
    }

    private void appendLog(String line) {
        SwingUtilities.invokeLater(() -> {
            txtLog.append("[" + LocalTime.now().format(TIME_FMT) + "] " + line + "\n");
            txtLog.setCaretPosition(txtLog.getDocument().getLength());
        });
    }

    private void leaveGroup() {
        Thread t = receiverThread;
        receiverThread = null;
        if (t != null) {
            t.interrupt();
        }
        if (socket != null) {
            try {
                if (groupAddress != null) {
                    socket.leaveGroup(groupAddress, null);
                }
            } catch (IOException ignored) {
                // Socket may already be closed.
            }
            socket.close();
            socket = null;
        }
        SwingUtilities.invokeLater(() -> {
            txtGroup.setEnabled(true);
            txtPort.setEnabled(true);
            txtMessage.setEnabled(false);
            btnSend.setEnabled(false);
            btnJoin.setText("Gia nhập");
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtGroup = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtPort = new javax.swing.JTextField();
        btnJoin = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtLog = new javax.swing.JTextArea();
        txtMessage = new javax.swing.JTextField();
        btnSend = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Multicast - Gửi và nhận thông điệp");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        jLabel1.setText("Multicast IP");

        txtGroup.setText("239.0.0.10");

        jLabel2.setText("Port");

        txtPort.setText("4446");

        btnJoin.setText("Gia nhập");
        btnJoin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnJoinActionPerformed(evt);
            }
        });

        txtLog.setEditable(false);
        txtLog.setColumns(20);
        txtLog.setRows(5);
        jScrollPane1.setViewportView(txtLog);

        txtMessage.setEnabled(false);
        txtMessage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMessageActionPerformed(evt);
            }
        });

        btnSend.setText("Gửi");
        btnSend.setEnabled(false);
        btnSend.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSendActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtGroup, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtPort, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnJoin, javax.swing.GroupLayout.DEFAULT_SIZE, 105, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtMessage)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnSend, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtGroup, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(txtPort, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnJoin))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMessage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSend))
                .addGap(18, 18, 18))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnJoinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJoinActionPerformed
        if (socket == null) {
            try {
                group = InetAddress.getByName(txtGroup.getText().trim());
                if (!group.isMulticastAddress()) {
                    JOptionPane.showMessageDialog(this, "Địa chỉ multicast phải thuộc dải 224.0.0.0 - 239.255.255.255");
                    return;
                }
                port = Integer.parseInt(txtPort.getText().trim());
                groupAddress = new InetSocketAddress(group, port);

                socket = new MulticastSocket(port);
                socket.setTimeToLive(1);
                socket.joinGroup(groupAddress, null);

                txtGroup.setEnabled(false);
                txtPort.setEnabled(false);
                txtMessage.setEnabled(true);
                btnSend.setEnabled(true);
                btnJoin.setText("Rời nhóm");
                appendLog("Đã gia nhập nhóm " + group.getHostAddress() + ":" + port);

                receiverThread = new Thread(() -> {
                    byte[] buf = new byte[65507];
                    while (!Thread.currentThread().isInterrupted() && receiverThread != null && socket != null && !socket.isClosed()) {
                        try {
                            DatagramPacket p = new DatagramPacket(buf, buf.length);
                            socket.receive(p);
                            String msg = new String(p.getData(), p.getOffset(), p.getLength(), StandardCharsets.UTF_8);
                            appendLog("Nhận từ " + p.getAddress().getHostAddress() + ":" + p.getPort() + " > " + msg);
                        } catch (IOException ex) {
                            if (receiverThread != null) {
                                appendLog("Lỗi nhận: " + ex.getMessage());
                                leaveGroup();
                            }
                            break;
                        }
                    }
                });
                receiverThread.start();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi gia nhập nhóm: " + ex.getMessage());
                leaveGroup();
            }
        } else {
            appendLog("Đã rời nhóm " + group.getHostAddress() + ":" + port);
            leaveGroup();
        }
    }//GEN-LAST:event_btnJoinActionPerformed

    private void txtMessageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMessageActionPerformed
        btnSendActionPerformed(evt);
    }//GEN-LAST:event_txtMessageActionPerformed

    private void btnSendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSendActionPerformed
        String msg = txtMessage.getText();
        if (msg.trim().isEmpty() || socket == null || socket.isClosed()) {
            return;
        }
        try {
            byte[] data = msg.getBytes(StandardCharsets.UTF_8);
            socket.send(new DatagramPacket(data, data.length, group, port));
            txtMessage.setText("");
            txtMessage.requestFocus();
        } catch (IOException ex) {
            appendLog("Lỗi gửi: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnSendActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        leaveGroup();
    }//GEN-LAST:event_formWindowClosing

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            ex.printStackTrace();
        }

        java.awt.EventQueue.invokeLater(() -> new frmMulticast().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnJoin;
    private javax.swing.JButton btnSend;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtGroup;
    private javax.swing.JTextArea txtLog;
    private javax.swing.JTextField txtMessage;
    private javax.swing.JTextField txtPort;
    // End of variables declaration//GEN-END:variables
}
