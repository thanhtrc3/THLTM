package com.mycompany.thuchanh2;

import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class BaiTap2 {

    /**
     * Chương trình chính.
     * Đọc file do người dùng nhập vào, tách nội dung thành các đoạn 100 byte
     * và ghi kết quả ra file Mang.txt.
     *
     * @param args tham số dòng lệnh, không được sử dụng
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap duong dan tap tin: ");
        String tenFile = sc.nextLine().trim();

        List<int[]> cacDoan = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(tenFile)) {
            int[] tam = new int[100];
            int dem = 0;
            int b;

            while ((b = fis.read()) != -1) {
                tam[dem++] = b;

                if (dem == 100) {
                    cacDoan.add(tam);
                    tam = new int[100];
                    dem = 0;
                }
            }

            if (dem > 0) {
                cacDoan.add(Arrays.copyOf(tam, dem));
            }
        } catch (IOException e) {
            System.out.println("Loi doc file: " + e.getMessage());
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("Mang.txt"))) {
            for (int i = 0; i < cacDoan.size(); i++) {
                int[] doan = cacDoan.get(i);
                bw.write("Doan " + (i + 1) + " (" + doan.length + " phan tu): ");
                for (int j = 0; j < doan.length; j++) {
                    bw.write(doan[j] + " ");
                }
                bw.newLine();
            }
            System.out.println("Da tach thanh " + cacDoan.size() + " doan va ghi vao Mang.txt");
        } catch (IOException e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }
}
