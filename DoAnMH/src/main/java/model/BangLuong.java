/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author PC_32
 */
public class BangLuong {
    private int id;
    private String maNV;
    private int thang;
    private int nam;
    private int soNgayCong;
    private double luongCoBan;
    private double phuCap;
    private double thuong;
    private double luongThucLinh;

    public BangLuong() {
    }

    public BangLuong(int id, String maNV, int thang, int nam,
                     int soNgayCong, double luongCoBan,
                     double phuCap, double thuong,
                     double luongThucLinh) {

        this.id = id;
        this.maNV = maNV;
        this.thang = thang;
        this.nam = nam;
        this.soNgayCong = soNgayCong;
        this.luongCoBan = luongCoBan;
        this.phuCap = phuCap;
        this.thuong = thuong;
        this.luongThucLinh = luongThucLinh;
    }

    public BangLuong(String maNV, int thang, int nam,
                     int soNgayCong, double luongCoBan,
                     double phuCap, double thuong,
                     double luongThucLinh) {

        this.maNV = maNV;
        this.thang = thang;
        this.nam = nam;
        this.soNgayCong = soNgayCong;
        this.luongCoBan = luongCoBan;
        this.phuCap = phuCap;
        this.thuong = thuong;
        this.luongThucLinh = luongThucLinh;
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

    public int getThang() {
        return thang;
    }

    public void setThang(int thang) {
        this.thang = thang;
    }

    public int getNam() {
        return nam;
    }

    public void setNam(int nam) {
        this.nam = nam;
    }

    public int getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(int soNgayCong) {
        this.soNgayCong = soNgayCong;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        this.luongCoBan = luongCoBan;
    }

    public double getPhuCap() {
        return phuCap;
    }

    public void setPhuCap(double phuCap) {
        this.phuCap = phuCap;
    }

    public double getThuong() {
        return thuong;
    }

    public void setThuong(double thuong) {
        this.thuong = thuong;
    }

    public double getLuongThucLinh() {
        return luongThucLinh;
    }

    public void setLuongThucLinh(double luongThucLinh) {
        this.luongThucLinh = luongThucLinh;
    }
}
