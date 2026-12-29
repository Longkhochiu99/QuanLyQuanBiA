package app.tv1_nentang.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnect {

    private static final String URL = "jdbc:mysql://localhost:3306/quanly_bia"
            + "?useUnicode=true&characterEncoding=UTF-8";
    private static final String USER = "root";
    // XAMPP mặc định không có mật khẩu
    private static final String PASS = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
    public static void main(String[] args) {
    try (Connection con = getConnection()) {
        System.out.println("Kết nối thành công: " + (con != null));
    } catch (SQLException e) {
        System.out.println("Lỗi kết nối: " + e.getMessage());
    }
}
}
