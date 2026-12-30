package app.tv1_nentang.util;

import java.awt.Component;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.JOptionPane;

/**
 * TV 1: Lớp hàm định dạng & hộp thoại thông báo dùng chung.
 * (Khung rỗng - TV 1 tự hoàn thiện phần thân các hàm)
 */
public final class FormatUtil {

    private static final DateTimeFormatter DATE_TIME_FMT
            = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private FormatUtil() {
    }

    public static String formatTien(double soTien) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.getDefault());
        symbols.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,##0", symbols);
        return df.format(soTien) + " đ";
    }

    public static String formatNgayGio(LocalDateTime thoiGian) {
        if (thoiGian == null) {
            return "";
        }
        return thoiGian.format(DATE_TIME_FMT);
    }

    public static void showInfo(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Thông báo",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showError(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Lỗi",
                JOptionPane.ERROR_MESSAGE);
    }

    public static boolean showConfirm(Component parent, String message) {
        int choice = JOptionPane.showConfirmDialog(parent, message, "Xác nhận",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return choice == JOptionPane.YES_OPTION;
    }
}
