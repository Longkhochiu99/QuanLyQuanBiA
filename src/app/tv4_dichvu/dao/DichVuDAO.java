package app.tv4_dichvu.dao;

import app.tv1_nentang.db.DBConnect;
import app.tv4_dichvu.model.DichVu;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class DichVuDAO {

    private DichVu mapRow(ResultSet rs) throws SQLException{
        return new DichVu(
                rs.getString("ma_dv"),
                rs.getString("ten_dv"),
                rs.getString("loai_dv"),
                rs.getDouble("don_gia"),
                rs.getInt("so_luong_ton"),
                rs.getString("trang_thai")      
        );
    }
    // lấy toàn bộ danh sách dịch vụ
    public List<DichVu> layTatCa() throws SQLException {
        String sql = "SELECT ma_dv, ten_dv, loai_dv, don_gia, so_luong_ton, trang_thai " + "FROM dich_vu ORDER BY ma_dv";
        List<DichVu> ds = new ArrayList<>();
        try (Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ds.add(mapRow(rs));
            }
        }
        return ds;
    }
    
  

    public List<DichVu> timKiemLoc(String tuKhoa, String loaiDV) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT ma_dv, ten_dv, loai_dv, don_gia, so_luong_ton, trang_thai FROM dich_vu WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (tuKhoa != null && !tuKhoa.trim().isEmpty()){
            sql.append(" AND (ma_dv LIKE ? OR ten_dv LIKE ? OR CAST(don_gia AS CHAR) LIKE ?)");
            String like = "%" + tuKhoa.trim() + "%";
            params.add(like);
            params.add(like);
            params.add(like);
        }
        if(loaiDV != null && !loaiDV.trim().isEmpty() && !"Tất cả".equals(loaiDV.trim())){
            sql.append(" AND loai_dv = ?");
            params.add(loaiDV.trim());
        }
        
        sql.append(" ORDER BY  ma_dv");
        
        List<DichVu> ds = new ArrayList<>();
        try (Connection con = DBConnect.getConnection();
                PreparedStatement ps = con.prepareStatement(sql.toString())){
            for (int i = 0; i < params.size(); i++){
                ps.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()){
                while (rs.next()) {
                    ds.add(mapRow(rs));
                }
            }
        }
        return ds;
    }

    public DichVu layTheoMa(String maDV) throws SQLException {
        String sql = "SELECT ma_dv, ten_dv, loai_dv, don_gia, so_luong_ton, trang_thai "
                + "FROM dich_vu WHERE ma_dv = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maDV);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }
        // Thêm dịch vụ mới
    public boolean them(DichVu dv) throws SQLException {
        String sql = "INSERT INTO dich_vu (ma_dv, ten_dv, loai_dv, don_gia, so_luong_ton, trang_thai) " + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnect.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, dv.getMaDV());
            ps.setString(2, dv.getTenDV());
            ps.setString(3, dv.getLoaiDV());
            ps.setDouble(4, dv.getDonGia());
            ps.setInt(5, dv.getSoLuongTon());
            ps.setString(6, dv.getTrangThai());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean sua(DichVu dv, String maDVCu) throws SQLException {
        String sql = "UPDATE dich_vu SET ma_dv=?, ten_dv=?, loai_dv=?, don_gia=?, so_luong_ton=?, trang_thai=? WHERE ma_dv=?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dv.getMaDV());
            ps.setString(2, dv.getTenDV());
            ps.setString(3, dv.getLoaiDV());
            ps.setDouble(4, dv.getDonGia());
            ps.setInt(5, dv.getSoLuongTon());
            ps.setString(6, dv.getTrangThai());
            ps.setString(7, maDVCu);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean xoa(String maDV) throws SQLException {
        String sql = "DELETE FROM dich_vu WHERE ma_dv = ?";
        try (Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, maDV);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean capNhatTonKho(String maDV, int soLuongThayDoi) throws SQLException {
        // TODO (TV 4): Cộng hoặc trừ so_luong_ton (không để âm)
        return false;
    }
}
