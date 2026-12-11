package com.mycompany.thuchanh2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BaiTap1 {

    /**
     * Chương trình chính.
     * Tạo ngẫu nhiên 10 phân số, ghi vào file phanso.dat, sau đó đọc lại
     * và in ra các phân số có mẫu là số nguyên tố.
     *
     * @param args tham số dòng lệnh, không được sử dụng
     */
    public static void main(String[] args) {
        String tenFile = "phanso.dat";
        Random rd = new Random();
        List<PhanSo> dsGhi = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            int tu = rd.nextInt(20) + 1;
            int mau = rd.nextInt(20) + 1;
            dsGhi.add(new PhanSo(tu, mau));
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(tenFile))) {
            oos.writeObject(dsGhi);
            System.out.println("Da ghi 10 phan so vao " + tenFile + ": " + dsGhi);
        } catch (Exception e) {
            System.out.println("Loi ghi file: " + e.getMessage());
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(tenFile))) {
            @SuppressWarnings("unchecked")
            List<PhanSo> dsDoc = (List<PhanSo>) ois.readObject();

            System.out.println("Cac phan so co mau la so nguyen to:");
            for (PhanSo ps : dsDoc) {
                if (ps.mauLaSoNguyenTo()) {
                    System.out.println(" " + ps);
                }
            }
        } catch (Exception e) {
            System.out.println("Loi doc file: " + e.getMessage());
            return;
        }
    }
}
