/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.Date;
/**
 *
 * @author PC_32
 */
public class ChamCong {
    private int id;
    private String maNV;
    private Date ngayLam;
    private String trangThai;

    public ChamCong() {
    }

    public ChamCong(int id, String maNV, Date ngayLam, String trangThai) {
        this.id = id;
        this.maNV = maNV;
        this.ngayLam = ngayLam;
        this.trangThai = trangThai;
    }

    public ChamCong(String maNV, Date ngayLam, String trangThai) {
        this.maNV = maNV;
        this.ngayLam = ngayLam;
        this.trangThai = trangThai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public Date getNgayLam() {
        return ngayLam;
    }

    public void setNgayLam(Date ngayLam) {
        this.ngayLam = ngayLam;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
}
