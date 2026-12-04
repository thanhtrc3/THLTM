
package com.mycompany.thuchanh2;

import java.io.Serializable;


public class PhanSo implements Serializable{
    private int tu;
    private int mau;
    
    public PhanSo(int tu, int mau){
        this.tu = tu;
        this.mau = mau;
    }
    
    public boolean mauLaSoNguyenTo(){
        if(mau < 2) return false;
        
        for (int i = 2; i*i <= mau; i++){
            if (mau % i == 0) return false;
        }
        return true;
    }
    
    @Override
    public String toString(){
        return tu + "/" + mau;
    }
}
