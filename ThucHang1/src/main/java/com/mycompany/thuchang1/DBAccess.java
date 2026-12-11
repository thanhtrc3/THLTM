/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.thuchang1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBAccess {
    private Connection con;
    private Statement stmt;

    /**
     * Khởi tạo đối tượng DBAccess.
     * Mở kết nối tới CSDL PostgreSQL và tạo Statement để thực thi câu lệnh SQL.
     */
    public DBAccess() {
        try {
            MyConnection mycon = new MyConnection();
            con = mycon.getConnection();
            stmt = con.createStatement();
        } catch (Exception e) {
        }
    }

    /**
     * Thực thi câu lệnh SQL cập nhật dữ liệu (INSERT, UPDATE, DELETE).
     *
     * @param str câu lệnh SQL cần thực thi
     * @return số dòng bị ảnh hưởng, hoặc -1 nếu xảy ra lỗi
     */
    public int Update(String str) {
        try {
            int i = stmt.executeUpdate(str);
            return i;
        } catch (Exception e) {
            return -1;
        }
    }

    /**
     * Thêm một tài khoản mới vào bảng taikhoan.
     *
     * @param username tên đăng nhập
     * @param password mật khẩu
     * @param duongdan đường dẫn lưu trữ của người dùng
     * @param quyen quyền sử dụng (0: Read, 1: Write, 2: Full)
     * @return số dòng được thêm, hoặc -1 nếu thất bại
     */
    public int insertTaiKhoan(String username, String password, String duongdan, int quyen) {
        if (con == null) {
            return -1;
        }
        String sql = "INSERT INTO taikhoan(username, password, path, per) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, duongdan);
            ps.setInt(4, quyen);
            return ps.executeUpdate();
        } catch (Exception e) {
            return -1;
        }
    }

    /**
     * Kiểm tra thông tin đăng nhập của người dùng.
     *
     * @param username tên đăng nhập
     * @param password mật khẩu
     * @return ResultSet chứa username nếu đúng, ngược lại trả về null
     */
    public ResultSet login(String username, String password) {
        if (con == null) {
            return null;
        }
        String sql = "SELECT username FROM taikhoan WHERE username = ? AND password = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            return ps.executeQuery();
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Thực thi câu lệnh SQL truy vấn dữ liệu.
     *
     * @param srt câu lệnh SQL cần thực thi
     * @return ResultSet chứa kết quả truy vấn, hoặc null nếu xảy ra lỗi
     */
    public ResultSet Query(String srt) {
        try {
            ResultSet rs = stmt.executeQuery(srt);
            return rs;
        } catch (Exception e) {
            return null;
        }
    }
}