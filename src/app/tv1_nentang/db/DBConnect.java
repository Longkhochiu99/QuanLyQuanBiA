package app.tv1_nentang.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * TV 1: Lớp kết nối CSDL MySQL dùng chung cho toàn dự án.
 * (Khung rỗng - TV 1 tự viết phần kết nối bên trong getConnection())
 */
public class DBConnect {

    private static final String URL = "jdbc:mysql://localhost:3306/quanly_bia"
            + "?useUnicode=true&characterEncoding=UTF-8";
    private static final String USER = "root";
    // XAMPP mặc định không có mật khẩu
    private static final String PASS = "";

    public static Connection getConnection() throws SQLException {
        // TODO (TV 1): Trả về DriverManager.getConnection(URL, USER, PASS);
        return DriverManager.getConnection(URL, USER, PASS);
        //return null;
    }
}
