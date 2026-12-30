package app.tv4_dichvu.model;

/**
 * TV 4: Model ánh xạ bảng dich_vu.
 */
public class DichVu {

    private String maDV;
    private String tenDV;
    private String loaiDV;      // Đồ uống / Đồ ăn / Khác
    private double donGia;
    private int soLuongTon;
    private String trangThai;   // CON_HANG / NGUNG_BAN

    public DichVu() {
    }

    public DichVu(String maDV, String tenDV, String loaiDV,
                  double donGia, int soLuongTon, String trangThai) {
        this.maDV = maDV;
        this.tenDV = tenDV;
        this.loaiDV = loaiDV;
        this.donGia = donGia;
        this.soLuongTon = soLuongTon;
        this.trangThai = trangThai;
    }

    public String getMaDV() { return maDV; }
    public void setMaDV(String maDV) { this.maDV = maDV; }

    public String getTenDV() { return tenDV; }
    public void setTenDV(String tenDV) { this.tenDV = tenDV; }

    public String getLoaiDV() { return loaiDV; }
    public void setLoaiDV(String loaiDV) { this.loaiDV = loaiDV; }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }

    public int getSoLuongTon() { return soLuongTon; }
    public void setSoLuongTon(int soLuongTon) { this.soLuongTon = soLuongTon; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
}
