package app.tv5_phienchoi.dao;

import app.tv5_phienchoi.model.ChiTietHD;
import app.tv5_phienchoi.model.HoaDon;
import java.sql.SQLException;
import java.util.List;

/**
 * TV 5: DAO xử lý nghiệp vụ phiên chơi (bảng hoa_don, ct_hoa_don,
 * đồng bộ trạng thái ban_bia và tồn kho dich_vu).
 * (Khung rỗng - TV 5 tự viết các câu lệnh SQL và Transaction)
 */
public class HoaDonDAO {

    public HoaDon layHoaDonDangMoTheoBan(String maBan) throws SQLException {
        // TODO (TV 5): Lấy hóa đơn có trang_thai = 'MO' của bàn maBan
        return null;
    }

    public List<ChiTietHD> layChiTietHoaDon(int maHD) throws SQLException {
        // TODO (TV 5): JOIN ct_hoa_don với dich_vu theo ma_hd
        return List.of();
    }

    public boolean moBan(String maBan, String tenDN) throws SQLException {
        // TODO (TV 5): Dùng Transaction: INSERT hoa_don (MO) + UPDATE ban_bia -> DANG_CHOI
        return false;
    }

    public boolean goiDichVu(int maHD, String maDV, int soLuong, double donGia) throws SQLException {
        // TODO (TV 5): Dùng Transaction: kiểm tra tồn kho, thêm/cộng dồn ct_hoa_don, trừ so_luong_ton
        return false;
    }

    public boolean xoaMon(int maHD, String maDV, int soLuongHoanLai) throws SQLException {
        // TODO (TV 5): Dùng Transaction: DELETE ct_hoa_don và cộng hoàn lại so_luong_ton
        return false;
    }

    public boolean thanhToan(int maHD, String maBan, double tienBan, double tienDV) throws SQLException {
        // TODO (TV 5): Dùng Transaction: cập nhật gio_ket_thuc, tiền, trạng thái DA_THANH_TOAN + trả ban_bia về TRONG
        return false;
    }
}
