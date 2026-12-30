package app.tv3_banbia.dao;

import app.tv1_nentang.db.DBConnect;
import app.tv1_nentang.util.UITheme;
import app.tv3_banbia.model.BanBia;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * TV 3: DAO truy vấn bảng ban_bia.
 * (Khung rỗng - TV 3 tự viết các câu lệnh SQL bằng PreparedStatement)
 */

public class BanBiaDAO 
{
    public List<BanBia> layTatCa() throws SQLException 
    {
        String sql = "SELECT * FROM ban_bia ORDER BY ma_ban";
        List<BanBia> ds = new ArrayList<>();
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) 
        {
            while (rs.next()) 
            {
                ds.add(new BanBia(
                        rs.getString("ma_ban"),
                        rs.getString("ten_ban"),
                        rs.getString("loai_ban"),
                        rs.getDouble("gia_gio"),
                        rs.getString("trang_thai")
                ));
            }
        }
        return ds;
    }
    
    public List<BanBia> timKiem(String tuKhoa) throws SQLException 
    {
        // TODO (TV 3): Tìm bàn theo ma_ban hoặc ten_ban (LIKE)
        String key = (tuKhoa == null) ? "" : tuKhoa.trim();
        if (key.isEmpty()) 
        {
            return layTatCa();
        }
        String pattern = "%" + key + "%";
        String keySo = key.replace(".", "").replace(",", "")
                .replace("đ", "").replace("Đ", "").replace(" ", "");
        String patternSo = keySo.matches("\\d+") ? "%" + keySo + "%" : "";
        String sql = "SELECT * FROM ban_bia "
                + "WHERE ma_ban LIKE ? OR ten_ban LIKE ? "
                + "OR loai_ban LIKE ? OR trang_thai LIKE ? "
                + "OR CAST(gia_gio AS CHAR) LIKE ? "
                + "ORDER BY ma_ban";

        List<BanBia> ds = new ArrayList<>();
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) 
        {
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ps.setString(3, pattern);
            ps.setString(4, pattern);
            ps.setString(5, patternSo);
            try (ResultSet rs = ps.executeQuery()) 
            {
                while (rs.next()) 
                {
                    ds.add(new BanBia(
                            rs.getString("ma_ban"),
                            rs.getString("ten_ban"),
                            rs.getString("loai_ban"),
                            rs.getDouble("gia_gio"),
                            rs.getString("trang_thai")
                    ));
                }
            }
        }
        return ds;
    }

    public BanBia layTheoMa(String maBan) throws SQLException 
    {
        // TODO (TV 3): Tìm 1 bàn theo khóa chính ma_ban
        String sql = "SELECT * FROM ban_bia WHERE ma_ban = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) 
        {
            ps.setString(1, maBan);
            try (ResultSet rs = ps.executeQuery()) 
            {
                if (rs.next()) 
                {
                    return new BanBia(
                            rs.getString("ma_ban"),
                            rs.getString("ten_ban"),
                            rs.getString("loai_ban"),
                            rs.getDouble("gia_gio"),
                            rs.getString("trang_thai")
                    );
                }
            }
        }
        return null;
    }

    public boolean them(BanBia ban) throws SQLException 
    {
        // TODO (TV 3): INSERT INTO ban_bia ...
        String sql = "INSERT INTO ban_bia (ma_ban, ten_ban, loai_ban, gia_gio, trang_thai) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) 
        {
            ps.setString(1, ban.getMaBan());
            ps.setString(2, ban.getTenBan());
            ps.setString(3, ban.getLoaiBan());
            ps.setDouble(4, ban.getGiaGio());
            ps.setString(5, ban.getTrangThai());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean sua(BanBia ban) throws SQLException 
    {
        // TODO (TV 3): UPDATE ban_bia SET ... WHERE ma_ban = ?
        String sql = "UPDATE ban_bia SET ten_ban = ?, loai_ban = ?, gia_gio = ?, trang_thai = ? "
                + "WHERE ma_ban = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) 
        {
            ps.setString(1, ban.getTenBan());
            ps.setString(2, ban.getLoaiBan());
            ps.setDouble(3, ban.getGiaGio());
            ps.setString(4, ban.getTrangThai());
            ps.setString(5, ban.getMaBan());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean xoa(String maBan) throws SQLException 
    {
        // TODO (TV 3): DELETE FROM ban_bia WHERE ma_ban = ? (lưu ý chặn xóa bàn DANG_CHOI)
        String sql = "DELETE FROM ban_bia WHERE ma_ban = ? AND trang_thai ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) 
        {
            ps.setString(1, maBan);
            ps.setString(2, UITheme.BAN_DANG_CHOI);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean capNhatTrangThai(String maBan, String trangThai) throws SQLException 
    {
        // TODO (TV 3): UPDATE ban_bia SET trang_thai = ? WHERE ma_ban = ?
        String sql = "UPDATE ban_bia SET trang_thai = ? WHERE ma_ban = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) 
        {
            ps.setString(1, trangThai);
            ps.setString(2, maBan);
            return ps.executeUpdate() > 0;
        }
    }
}
