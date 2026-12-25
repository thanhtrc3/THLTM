package udp624;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.nio.charset.StandardCharsets;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * Bài thực hành 6.2.4 - Chương trình chat nhóm dùng UDP Multicast.
 */
public class frmChat extends javax.swing.JFrame implements Runnable {

    private InetAddress group;
    private InetSocketAddress groupAddress;
    private int port;
    private String nick;
    private volatile Thread mythread;
    private MulticastSocket socket;
    private DatagramPacket truyen;
    private DatagramPacket nhan;

    public frmChat() {
        initComponents();
        txtchat.setEnabled(false);
        txtnoidung.setEnabled(false);
        btnsend.setEnabled(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtgroup = new javax.swing.JTextField();
        txtport = new javax.swing.JTextField();
        txtnick = new javax.swing.JTextField();
        btnketnoi = new javax.swing.JButton();
        btndong = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtchat = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtnoidung = new javax.swing.JTextArea();
        btnsend = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Chương trình chat dùng Multicast");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        jLabel1.setText("Nhập địa chỉ Multicast");

        jLabel2.setText("Port");

        jLabel3.setText("Nick");

        txtgroup.setText("239.0.0.36");

        txtport.setText("1234");

        txtnick.setText("Tuấn");

        btnketnoi.setText("Kết nối");
        btnketnoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnketnoiActionPerformed(evt);
            }
        });

        btndong.setText("Đóng");
        btndong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btndongActionPerformed(evt);
            }
        });

        txtchat.setEditable(false);
        txtchat.setColumns(20);
        txtchat.setRows(5);
        jScrollPane1.setViewportView(txtchat);

        txtnoidung.setColumns(20);
        txtnoidung.setRows(3);
        jScrollPane2.setViewportView(txtnoidung);

        btnsend.setText("Send");
        btnsend.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsendActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtgroup, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                            .addComponent(txtport)
                            .addComponent(txtnick)))
                    .addComponent(btnketnoi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btndong, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnsend, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(txtgroup, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtport, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtnick, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(btnketnoi)
                        .addGap(0, 89, Short.MAX_VALUE))
                    .addComponent(jScrollPane1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 68, Short.MAX_VALUE)
                    .addComponent(btnsend, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btndong, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(16, 16, 16))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void disconnect() {
        Thread t = mythread;
        mythread = null;
        if (t != null) {
            t.interrupt();
        }
        if (socket != null) {
            try {
                if (groupAddress != null) {
                    socket.leaveGroup(groupAddress, null);
                }
            } catch (IOException ignored) {
                // Socket may already be closed or not joined.
            }
            socket.close();
            socket = null;
        }
        SwingUtilities.invokeLater(() -> {
            txtchat.setEnabled(false);
            txtnoidung.setEnabled(false);
            btnsend.setEnabled(false);
            txtgroup.setEnabled(true);
            txtport.setEnabled(true);
            txtnick.setEnabled(true);
            btnketnoi.setText("Kết nối");
        });
    }

    private void btnketnoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnketnoiActionPerformed
        if (btnketnoi.getText().equals("Kết nối")) {
            try {
                group = InetAddress.getByName(txtgroup.getText().trim());
                if (!group.isMulticastAddress()) {
                    JOptionPane.showMessageDialog(this, "Địa chỉ nhập sai! (Phải nằm trong dải 224.0.0.0 - 239.255.255.255)");
                    return;
                }
                nick = txtnick.getText().trim();
                if (nick.isEmpty()) {
                    nick = "User";
                }
                port = Integer.parseInt(txtport.getText().trim());
                groupAddress = new InetSocketAddress(group, port);

                socket = new MulticastSocket(port);
                socket.setTimeToLive(1);
                socket.joinGroup(groupAddress, null);

                truyen = new DatagramPacket(new byte[1], 1, group, port);
                nhan = new DatagramPacket(new byte[65507], 65507);

                btnketnoi.setText("Ngắt kết nối");
                txtchat.setEnabled(true);
                txtnoidung.setEnabled(true);
                btnsend.setEnabled(true);
                txtgroup.setEnabled(false);
                txtport.setEnabled(false);
                txtnick.setEnabled(false);

                mythread = new Thread(this);
                mythread.start();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi kết nối: " + e.getMessage());
                disconnect();
            }
        } else {
            disconnect();
        }
    }//GEN-LAST:event_btnketnoiActionPerformed

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted() && mythread != null && socket != null && !socket.isClosed()) {
                nhan.setLength(nhan.getData().length);
                socket.receive(nhan);
                String message = new String(nhan.getData(), nhan.getOffset(),
                        nhan.getLength(), StandardCharsets.UTF_8);
                SwingUtilities.invokeLater(() -> {
                    txtchat.append("Nhận được : " + message + "\n");
                    txtchat.setCaretPosition(txtchat.getDocument().getLength());
                });
            }
        } catch (IOException e) {
            if (mythread != null) {
                SwingUtilities.invokeLater(() -> txtchat.append("Lỗi kết nối: " + e.getMessage() + "\n"));
                disconnect();
            }
        }
    }

    private void btnsendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsendActionPerformed
        String content = txtnoidung.getText();
        if (content.trim().isEmpty() || socket == null || socket.isClosed()) {
            return;
        }
        try {
            byte[] utf = (nick + ": " + content).getBytes(StandardCharsets.UTF_8);
            truyen.setData(utf);
            truyen.setLength(utf.length);
            socket.send(truyen);
            txtnoidung.setText("");
            txtnoidung.requestFocus();
        } catch (IOException e) {
            if (mythread != null) {
                txtchat.append("Lỗi gửi: " + e.getMessage() + "\n");
                disconnect();
            }
        }
    }//GEN-LAST:event_btnsendActionPerformed

    private void btndongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndongActionPerformed
        disconnect();
        System.exit(0);
    }//GEN-LAST:event_btndongActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        disconnect();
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

        java.awt.EventQueue.invokeLater(() -> new frmChat().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btndong;
    private javax.swing.JButton btnketnoi;
    private javax.swing.JButton btnsend;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea txtchat;
    private javax.swing.JTextField txtgroup;
    private javax.swing.JTextField txtnick;
    private javax.swing.JTextArea txtnoidung;
    private javax.swing.JTextField txtport;
    // End of variables declaration//GEN-END:variables
}
