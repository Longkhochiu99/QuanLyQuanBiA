package app.tv4_dichvu.ui;

import app.tv1_nentang.util.UITheme;
import app.tv4_dichvu.dao.DichVuDAO;
import app.tv4_dichvu.model.DichVu;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLIntegrityConstraintViolationException;
public class DichVuForm extends javax.swing.JPanel {
private final DichVuDAO dao = new DichVuDAO();
private final DecimalFormat dfTien = new DecimalFormat("#,###");
private List<DichVu> dsHienTai = new ArrayList<>();
private String maDVCu = null;


public DichVuForm() {
    initComponents();
    UITheme.styleTable(tblDichVu);
    spnSoLuongTon.setModel(new SpinnerNumberModel(0, 0, Integer.MAX_VALUE, 1));

    tblDichVu.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            hienThiDongDuocChon();
       }
    });
    taiDanhSach();
}
private void taiDanhSach() {
    try {
        capNhatBang(dao.layTatCa());
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Không thể tải danh sách dịch vụ:\n" + ex.getMessage(),
                "Lỗi CSDL", JOptionPane.ERROR_MESSAGE);
    }
}

private void capNhatBang(List<DichVu> ds) {
    this.dsHienTai = ds;
    DefaultTableModel model = (DefaultTableModel) tblDichVu.getModel();
    model.setRowCount(0); // Xóa dữ liệu cũ trên bảng
    for (DichVu dv : ds) {
        model.addRow(new Object[]{
            dv.getMaDV(),
            dv.getTenDV(),
            dv.getLoaiDV(),
            dfTien.format(dv.getDonGia()) + " đ",
            dv.getSoLuongTon(),
            dv.getTrangThai()
        });
    }
    lblTongSo.setText("Tổng số: " + ds.size() + " dịch vụ");
}

private void hienThiDongDuocChon(){
    int row = tblDichVu.getSelectedRow();
    if(row<0 || row >= dsHienTai.size()){
        return;
    }
    DichVu dv = dsHienTai.get(row);
    txtMaDV.setText(dv.getMaDV());
    txtTenDV.setText(dv.getTenDV());
    cboLoaiDV.setSelectedItem(dv.getLoaiDV());
    double donGia = dv.getDonGia();
    if (donGia == Math.rint(donGia)) {
        txtDonGia.setText(String.valueOf((long) donGia));
    } else {
        txtDonGia.setText(String.valueOf(donGia));
    }
    spnSoLuongTon.setValue(dv.getSoLuongTon());
    cboTrangThai.setSelectedItem(dv.getTrangThai());
}

private DichVu docDuLieuForm(){
    String maDV = txtMaDV.getText().trim();
    String tenDV = txtTenDV.getText().trim();
    String loaiDV = String.valueOf(cboLoaiDV.getSelectedItem());
    String donGiaStr = txtDonGia.getText().trim().replace(",", "").replace(" ", "");
    int soLuongTon = ((Number) spnSoLuongTon.getValue()).intValue();
    String trangThai = String.valueOf(cboTrangThai.getSelectedItem());
    
    if (maDV.isEmpty() || tenDV.isEmpty() || donGiaStr.isEmpty()){
        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ Mã DV, Tên dịch vụ và Đơn giá!","Thiếu thông tin",JOptionPane.WARNING_MESSAGE);
        return null;
    }
    if (maDV.length() > 10 ){
        JOptionPane.showMessageDialog(this, "Mã DV không được vượt quá 10 ký tự!","Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
        txtMaDV.requestFocus();
        return null;
    }
    
    double donGia;
    try{
        donGia = Double.parseDouble(donGiaStr);
    }catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Đơn giá phải là số hợp lệ!", "Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
        txtDonGia.requestFocus();
        return null;
    }
    if (donGia <= 0) {
    JOptionPane.showMessageDialog(this, "Đơn giá phải lớn hơn 0!",
            "Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
    txtDonGia.requestFocus();
    return null;
}
    if(soLuongTon == 0 && "CON_HANG".equals(trangThai)) {
        JOptionPane.showMessageDialog(this,"Số lượng tồn bằng 0 thì trạng thái không thể là CON_HANG!" ,"Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
        spnSoLuongTon.requestFocus();
        return null;
    }
    
    return new DichVu(maDV, tenDV, loaiDV, donGia, soLuongTon, trangThai);
}

private void lamMoiForm(boolean taiLaiBang){
    txtMaDV.setText("");
    txtMaDV.setEditable(true);
    txtTenDV.setText("");
    cboLoaiDV.setSelectedIndex(0);
    txtDonGia.setText("");
    spnSoLuongTon.setValue(0);
    cboTrangThai.setSelectedIndex(0);
    tblDichVu.clearSelection();
    if(taiLaiBang){
        txtTim.setText("");
        cboLocLoai.setSelectedIndex(0);
        taiDanhSach();
    }
    txtMaDV.requestFocus();
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        pnlCenter = new javax.swing.JPanel();
        pnlTop = new javax.swing.JPanel();
        pnlForm = new javax.swing.JPanel();
        lblMaDV = new javax.swing.JLabel();
        txtMaDV = new javax.swing.JTextField();
        lblTenDV = new javax.swing.JLabel();
        txtTenDV = new javax.swing.JTextField();
        lblLoaiDV = new javax.swing.JLabel();
        cboLoaiDV = new javax.swing.JComboBox<>();
        lblDonGia = new javax.swing.JLabel();
        txtDonGia = new javax.swing.JTextField();
        lblSoLuongTon = new javax.swing.JLabel();
        spnSoLuongTon = new javax.swing.JSpinner();
        lblTrangThai = new javax.swing.JLabel();
        cboTrangThai = new javax.swing.JComboBox<>();
        pnlButtons = new javax.swing.JPanel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        lblTim = new javax.swing.JLabel();
        txtTim = new javax.swing.JTextField();
        cboLocLoai = new javax.swing.JComboBox<>();
        btnTim = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDichVu = new javax.swing.JTable();
        lblTongSo = new javax.swing.JLabel();

        setBackground(new java.awt.Color(248, 250, 252));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));
        setLayout(new java.awt.BorderLayout(0, 10));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(20, 83, 45));
        lblTitle.setText("Quản lý Dịch vụ / Menu");
        add(lblTitle, java.awt.BorderLayout.NORTH);

        pnlCenter.setOpaque(false);
        pnlCenter.setLayout(new java.awt.BorderLayout(0, 10));

        pnlTop.setOpaque(false);
        pnlTop.setLayout(new java.awt.BorderLayout(0, 6));

        pnlForm.setBackground(new java.awt.Color(255, 255, 255));
        pnlForm.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông tin dịch vụ"));
        pnlForm.setLayout(new java.awt.GridLayout(3, 4, 12, 10));

        lblMaDV.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblMaDV.setText("Mã DV:");
        pnlForm.add(lblMaDV);
        pnlForm.add(txtMaDV);

        lblTenDV.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTenDV.setText("Tên dịch vụ:");
        pnlForm.add(lblTenDV);
        pnlForm.add(txtTenDV);

        lblLoaiDV.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblLoaiDV.setText("Loại DV:");
        pnlForm.add(lblLoaiDV);

        cboLoaiDV.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Đồ uống", "Đồ ăn", "Khác" }));
        pnlForm.add(cboLoaiDV);

        lblDonGia.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblDonGia.setText("Đơn giá (đ):");
        pnlForm.add(lblDonGia);
        pnlForm.add(txtDonGia);

        lblSoLuongTon.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblSoLuongTon.setText("Số lượng tồn:");
        pnlForm.add(lblSoLuongTon);
        pnlForm.add(spnSoLuongTon);

        lblTrangThai.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTrangThai.setText("Trạng thái:");
        pnlForm.add(lblTrangThai);

        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "CON_HANG", "NGUNG_BAN" }));
        pnlForm.add(cboTrangThai);

        pnlTop.add(pnlForm, java.awt.BorderLayout.CENTER);

        pnlButtons.setOpaque(false);
        pnlButtons.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 5));

        btnThem.setBackground(new java.awt.Color(22, 163, 74));
        btnThem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setText("Thêm");
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });
        pnlButtons.add(btnThem);

        btnSua.setBackground(new java.awt.Color(37, 99, 235));
        btnSua.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSua.setForeground(new java.awt.Color(255, 255, 255));
        btnSua.setText("Sửa");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });
        pnlButtons.add(btnSua);

        btnXoa.setBackground(new java.awt.Color(220, 38, 38));
        btnXoa.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setText("Xóa");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });
        pnlButtons.add(btnXoa);

        btnLamMoi.setBackground(new java.awt.Color(100, 116, 139));
        btnLamMoi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnLamMoi.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoi.setText("Làm mới");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });
        pnlButtons.add(btnLamMoi);

        lblTim.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTim.setText("  Tìm:");
        pnlButtons.add(lblTim);

        txtTim.setColumns(12);
        pnlButtons.add(txtTim);

        cboLocLoai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Đồ uống", "Đồ ăn", "Khác" }));
        pnlButtons.add(cboLocLoai);

        btnTim.setBackground(new java.awt.Color(20, 83, 45));
        btnTim.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTim.setForeground(new java.awt.Color(255, 255, 255));
        btnTim.setText("Tìm / Lọc");
        btnTim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimActionPerformed(evt);
            }
        });
        pnlButtons.add(btnTim);

        pnlTop.add(pnlButtons, java.awt.BorderLayout.SOUTH);

        pnlCenter.add(pnlTop, java.awt.BorderLayout.NORTH);

        jScrollPane1.setFont(new java.awt.Font("Segoe UI Emoji", 0, 12)); // NOI18N

        tblDichVu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblDichVu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã DV", "Tên dịch vụ", "Loại", "Đơn giá", "Tồn kho", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDichVu.setRowHeight(28);
        jScrollPane1.setViewportView(tblDichVu);

        pnlCenter.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        add(pnlCenter, java.awt.BorderLayout.CENTER);

        lblTongSo.setForeground(new java.awt.Color(100, 116, 139));
        lblTongSo.setText("Tổng số: 0 dịch vụ");
        add(lblTongSo, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
    DichVu dv = docDuLieuForm();
    if (dv == null){
        return;
    }
    try{
        if(dao.layTheoMa(dv.getMaDV()) != null){
            JOptionPane.showMessageDialog(this, "Mã dịch vụ \"" + dv.getMaDV() + "\" đã tồn tại!", "Trùng mã", JOptionPane.WARNING_MESSAGE);
            txtMaDV.requestFocus();
            return;
        }
        if(dao.them(dv)){
            JOptionPane.showMessageDialog(this, "Thêm dịch vụ thành công!");
            lamMoiForm(true);
        }else{
            JOptionPane.showMessageDialog(this, "Không thể thêm dịch vụ!", "Thông báo", JOptionPane.ERROR_MESSAGE);
        }
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(this, "Lỗi khi thêm dịch vụ:\n" + ex.getMessage(), "Lỗi CSDL", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        int row = tblDichVu.getSelectedRow();
    if (row < 0) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn dịch vụ cần sửa!");
        return;
    }
    DichVu dv = docDuLieuForm();
    if (dv == null) return;

    String maDVCu = tblDichVu.getValueAt(row, 0).toString();
    try {
        if (dao.sua(dv, maDVCu)) {
            JOptionPane.showMessageDialog(this, "Cập nhật dịch vụ thành công!");
            taiDanhSach();
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Lỗi khi cập nhật:\n" + ex.getMessage(),
                "Lỗi CSDL", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        String maDV = txtMaDV.getText().trim();
        if (maDV.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn dịch vụ cần xóa từ bảng!",
                    "Chưa chọn dịch vụ", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int xacNhan = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa dịch vụ \"" + maDV + "\"?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        if (xacNhan != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            if (dao.xoa(maDV)) {
                JOptionPane.showMessageDialog(this, "Xóa dịch vụ thành công!");
                lamMoiForm(true);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Không tìm thấy dịch vụ có mã \"" + maDV + "\"!",
                        "Thông báo", JOptionPane.WARNING_MESSAGE);
            }
        }catch (SQLIntegrityConstraintViolationException ex) {
        JOptionPane.showMessageDialog(this,
                "Không thể xóa dịch vụ \"" + maDV + "\" vì đã có trong hóa đơn.\n"
                + "Hãy chuyển trạng thái sang NGUNG_BAN thay vì xóa.",
                "Không thể xóa", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Lỗi khi xóa dịch vụ:\n" + ex.getMessage(), "Lỗi CSDL", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        lamMoiForm(true);
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnTimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimActionPerformed
        String tuKhoa = txtTim.getText().trim();
        String LoaiDV = String.valueOf(cboLocLoai.getSelectedItem());
        try{
            capNhatBang(dao.timKiemLoc(tuKhoa, LoaiDV));
        }catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi tìm kiếm dịch vụ:\n" + ex.getMessage(), "Lỗi CSDL", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnTimActionPerformed

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            javax.swing.JFrame f = new javax.swing.JFrame("Test - DichVuForm (TV 4)");
            f.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            f.setSize(980, 620);
            f.setLocationRelativeTo(null);
            f.setContentPane(new DichVuForm());
            f.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTim;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboLoaiDV;
    private javax.swing.JComboBox<String> cboLocLoai;
    private javax.swing.JComboBox<String> cboTrangThai;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDonGia;
    private javax.swing.JLabel lblLoaiDV;
    private javax.swing.JLabel lblMaDV;
    private javax.swing.JLabel lblSoLuongTon;
    private javax.swing.JLabel lblTenDV;
    private javax.swing.JLabel lblTim;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTongSo;
    private javax.swing.JLabel lblTrangThai;
    private javax.swing.JPanel pnlButtons;
    private javax.swing.JPanel pnlCenter;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JSpinner spnSoLuongTon;
    private javax.swing.JTable tblDichVu;
    private javax.swing.JTextField txtDonGia;
    private javax.swing.JTextField txtMaDV;
    private javax.swing.JTextField txtTenDV;
    private javax.swing.JTextField txtTim;
    // End of variables declaration//GEN-END:variables
}
