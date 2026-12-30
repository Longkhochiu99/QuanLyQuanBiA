package app.tv4_dichvu.dao;

import app.tv4_dichvu.model.DichVu;
import java.sql.SQLException;
import java.util.List;

/**
 * TV 4: DAO truy vấn bảng dich_vu.
 * (Khung rỗng - TV 4 tự viết các câu lệnh SQL bằng PreparedStatement)
 */
public class DichVuDAO {

    public List<DichVu> layTatCa() throws SQLException {
        // TODO (TV 4): SELECT * FROM dich_vu ORDER BY ma_dv
        return List.of();
    }

    public List<DichVu> timKiemLoc(String tuKhoa, String loaiDV) throws SQLException {
        // TODO (TV 4): Tìm kiếm kết hợp theo tên/mã (LIKE) và lọc theo loại dịch vụ
        return List.of();
    }

    public DichVu layTheoMa(String maDV) throws SQLException {
        // TODO (TV 4): Lấy 1 dịch vụ theo khóa chính ma_dv
        return null;
    }

    public boolean them(DichVu dv) throws SQLException {
        // TODO (TV 4): INSERT INTO dich_vu ...
        return false;
    }

    public boolean sua(DichVu dv) throws SQLException {
        // TODO (TV 4): UPDATE dich_vu SET ... WHERE ma_dv = ?
        return false;
    }

    public boolean xoa(String maDV) throws SQLException {
        // TODO (TV 4): DELETE FROM dich_vu WHERE ma_dv = ?
        return false;
    }

    public boolean capNhatTonKho(String maDV, int soLuongThayDoi) throws SQLException {
        // TODO (TV 4): Cộng hoặc trừ so_luong_ton (không để âm)
        return false;
    }
}
