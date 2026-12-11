/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.thuchanh2;

import java.io.Serializable;

/**
 *
 * @author ubuntu
 */
public class PhanSo implements Serializable {

    private int tu;
    private int mau;

    /**
     * Tạo một phân số với tử số và mẫu số cho trước.
     *
     * @param tu tử số
     * @param mau mẫu số
     */
    public PhanSo(int tu, int mau) {
        this.tu = tu;
        this.mau = mau;
    }

    /**
     * Kiểm tra mẫu số có phải là số nguyên tố hay không.
     *
     * @return true nếu mẫu số là số nguyên tố, ngược lại false
     */
    public boolean mauLaSoNguyenTo() {
        if (mau < 2) {
            return false;
        }
        for (int i = 2; i * i <= mau; i++) {
            if (mau % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Trả về chuỗi biểu diễn phân số theo dạng "tử/mẫu".
     *
     * @return chuỗi dạng tu/mau
     */
    @Override
    public String toString() {
        return tu + "/" + mau;
    }
}
