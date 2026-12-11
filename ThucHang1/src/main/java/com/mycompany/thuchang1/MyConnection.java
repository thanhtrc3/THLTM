package com.mycompany.thuchang1;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class MyConnection {

    /**
     * Tạo kết nối tới CSDL PostgreSQL chạy trên máy cục bộ.
     *
     * @return đối tượng Connection nếu kết nối thành công, ngược lại trả về null
     */
    public Connection getConnection() {

        try {
            Class.forName("org.postgresql.Driver");
            String url = "jdbc:postgresql://localhost:5432/postgres";
            String user = "postgres";
            String password = "123456"; 
            Connection con = DriverManager.getConnection(url,user,password);
            System.out.println("Ket noi thanh cong");
            return con;

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,ex.toString(),"Lỗi",JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}