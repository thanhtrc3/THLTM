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

    public DBAccess() {
        try {
            MyConnection mycon = new MyConnection();
            con = mycon.getConnection();
            stmt = con.createStatement();
        } catch (Exception e) {
        }
    }

    public int Update(String str) {
        try {
            int i = stmt.executeUpdate(str);
            return i;
        } catch (Exception e) {
            return -1;
        }
    }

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

    public ResultSet Query(String srt) {
        try {
            ResultSet rs = stmt.executeQuery(srt);
            return rs;
        } catch (Exception e) {
            return null;
        }
    }
}