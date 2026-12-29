-- Tạo CSDL Quản lý quán bi-a (Import vào phpMyAdmin -> tab SQL)
CREATE DATABASE IF NOT EXISTS quanly_bia
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE quanly_bia;

-- 1. Bảng tài khoản đăng nhập & phân quyền (TV 2)
CREATE TABLE IF NOT EXISTS taikhoan (
    ten_dn     VARCHAR(30)  PRIMARY KEY,
    salt       VARCHAR(32)  NOT NULL,
    mat_khau   CHAR(64)     NOT NULL, -- SHA-256(salt + mật khẩu), dạng hex
    ho_ten     VARCHAR(100) NOT NULL,
    vai_tro    VARCHAR(20)  NOT NULL DEFAULT 'NHAN_VIEN',
    trang_thai VARCHAR(20)  NOT NULL DEFAULT 'HOAT_DONG',
    CONSTRAINT chk_tk_vaitro    CHECK (vai_tro IN ('ADMIN', 'NHAN_VIEN')),
    CONSTRAINT chk_tk_trangthai CHECK (trang_thai IN ('HOAT_DONG', 'BI_KHOA'))
);

-- 2. Bảng bàn bi-a (TV 3)
CREATE TABLE IF NOT EXISTS ban_bia (
    ma_ban     VARCHAR(10)   PRIMARY KEY,
    ten_ban    VARCHAR(50)   NOT NULL,
    loai_ban   VARCHAR(20)   NOT NULL, -- Pool / Carom / Snooker / VIP
    gia_gio    DECIMAL(10,2) NOT NULL,
    trang_thai VARCHAR(20)   NOT NULL DEFAULT 'TRONG',
    CONSTRAINT chk_ban_giagio    CHECK (gia_gio > 0),
    CONSTRAINT chk_ban_trangthai CHECK (trang_thai IN ('TRONG', 'DANG_CHOI', 'BAO_TRI'))
);

-- 3. Bảng dịch vụ / menu đồ ăn, thức uống (TV 4)
CREATE TABLE IF NOT EXISTS dich_vu (
    ma_dv        VARCHAR(10)   PRIMARY KEY,
    ten_dv       VARCHAR(100)  NOT NULL,
    loai_dv      VARCHAR(30)   NOT NULL, -- Đồ uống / Đồ ăn / Khác
    don_gia      DECIMAL(10,2) NOT NULL,
    so_luong_ton INT           NOT NULL DEFAULT 0,
    trang_thai   VARCHAR(20)   NOT NULL DEFAULT 'CON_HANG',
    CONSTRAINT chk_dv_dongia    CHECK (don_gia > 0),
    CONSTRAINT chk_dv_ton       CHECK (so_luong_ton >= 0),
    CONSTRAINT chk_dv_trangthai CHECK (trang_thai IN ('CON_HANG', 'NGUNG_BAN'))
);

-- 4. Bảng hóa đơn / phiên chơi (TV 5)
CREATE TABLE IF NOT EXISTS hoa_don (
    ma_hd        INT           AUTO_INCREMENT PRIMARY KEY,
    ma_ban       VARCHAR(10)   NOT NULL,
    ten_dn       VARCHAR(30)   NOT NULL,
    gio_bat_dau  DATETIME      NOT NULL,
    gio_ket_thuc DATETIME      NULL,
    tien_ban     DECIMAL(12,2) NOT NULL DEFAULT 0,
    tien_dv      DECIMAL(12,2) NOT NULL DEFAULT 0,
    tong_tien    DECIMAL(12,2) NOT NULL DEFAULT 0,
    trang_thai   VARCHAR(20)   NOT NULL DEFAULT 'MO',
    CONSTRAINT chk_hd_trangthai CHECK (trang_thai IN ('MO', 'DA_THANH_TOAN')),
    CONSTRAINT fk_hd_ban      FOREIGN KEY (ma_ban) REFERENCES ban_bia(ma_ban),
    CONSTRAINT fk_hd_taikhoan FOREIGN KEY (ten_dn) REFERENCES taikhoan(ten_dn)
);

-- 5. Bảng chi tiết hóa đơn (các dịch vụ gọi thêm trong phiên chơi) (TV 5)
CREATE TABLE IF NOT EXISTS ct_hoa_don (
    ma_hd    INT           NOT NULL,
    ma_dv    VARCHAR(10)   NOT NULL,
    so_luong INT           NOT NULL,
    don_gia  DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (ma_hd, ma_dv),
    CONSTRAINT chk_ct_soluong CHECK (so_luong > 0),
    CONSTRAINT chk_ct_dongia  CHECK (don_gia > 0),
    CONSTRAINT fk_ct_hd FOREIGN KEY (ma_hd) REFERENCES hoa_don(ma_hd) ON DELETE CASCADE,
    CONSTRAINT fk_ct_dv FOREIGN KEY (ma_dv) REFERENCES dich_vu(ma_dv)
);

-- ============================================================
-- DỮ LIỆU MẪU ĐỂ TEST
-- ============================================================

-- Tài khoản mẫu:
--   admin / utt@2026 (ADMIN)
--   nv01  / 123456   (NHAN_VIEN)
INSERT INTO taikhoan (ten_dn, salt, mat_khau, ho_ten, vai_tro, trang_thai) VALUES
('admin', 'a1b2c3d4e5f6', SHA2(CONCAT('a1b2c3d4e5f6', 'utt@2026'), 256), 'Quản trị viên', 'ADMIN', 'HOAT_DONG'),
('nv01',  'f6e5d4c3b2a1', SHA2(CONCAT('f6e5d4c3b2a1', '123456'),   256), 'Nguyễn Văn Hùng', 'NHAN_VIEN', 'HOAT_DONG');

-- Danh sách bàn mẫu
INSERT INTO ban_bia (ma_ban, ten_ban, loai_ban, gia_gio, trang_thai) VALUES
('B01', 'Bàn 01', 'Pool',    60000, 'DANG_CHOI'),
('B02', 'Bàn 02', 'Pool',    60000, 'TRONG'),
('B03', 'Bàn 03', 'Pool',    60000, 'TRONG'),
('B04', 'Bàn 04', 'Carom',   70000, 'TRONG'),
('B05', 'Bàn 05', 'Snooker', 80000, 'BAO_TRI'),
('B06', 'Bàn 06', 'VIP',    120000, 'TRONG');

-- Danh sách dịch vụ / menu mẫu
INSERT INTO dich_vu (ma_dv, ten_dv, loai_dv, don_gia, so_luong_ton, trang_thai) VALUES
('DV01', 'Sting dâu',        'Đồ uống', 15000, 50, 'CON_HANG'),
('DV02', 'Coca-Cola',        'Đồ uống', 15000, 48, 'CON_HANG'),
('DV03', 'Red Bull',         'Đồ uống', 20000, 30, 'CON_HANG'),
('DV04', 'Nước suối Aquafina','Đồ uống', 10000, 60, 'CON_HANG'),
('DV05', 'Mì tôm trứng',     'Đồ ăn',   25000, 40, 'CON_HANG'),
('DV06', 'Khô gà lá chanh',  'Đồ ăn',   30000, 25, 'CON_HANG'),
('DV07', 'Khăn lạnh',        'Khác',     5000, 100,'CON_HANG');

-- 15 dữ liệu dịch vụ bổ sung
INSERT INTO dich_vu (ma_dv, ten_dv, loai_dv, don_gia, so_luong_ton, trang_thai) VALUES
('DV08', 'Pepsi',                 'Đồ uống', 15000, 45, 'CON_HANG'),
('DV09', '7Up',                   'Đồ uống', 15000, 40, 'CON_HANG'),
('DV10', 'Mirinda cam',           'Đồ uống', 15000, 35, 'CON_HANG'),
('DV11', 'Trà xanh 0 độ',         'Đồ uống', 15000, 40, 'CON_HANG'),
('DV12', 'C2 trà xanh',           'Đồ uống', 12000, 50, 'CON_HANG'),
('DV13', 'Number 1',              'Đồ uống', 15000, 30, 'CON_HANG'),
('DV14', 'Nước khoáng Lavie',     'Đồ uống', 10000, 55, 'CON_HANG'),
('DV15', 'Cà phê đóng chai',      'Đồ uống', 18000, 25, 'CON_HANG'),
('DV16', 'Mì tôm bò',             'Đồ ăn',   25000, 30, 'CON_HANG'),
('DV17', 'Mì tôm xúc xích',       'Đồ ăn',   30000, 35, 'CON_HANG'),
('DV18', 'Bánh mì xúc xích',      'Đồ ăn',   20000, 20, 'CON_HANG'),
('DV19', 'Snack khoai tây',       'Đồ ăn',   12000, 40, 'CON_HANG'),
('DV20', 'Hướng dương',           'Đồ ăn',   15000, 30, 'CON_HANG'),
('DV21', 'Kẹo cao su',            'Khác',     5000, 50, 'CON_HANG'),
('DV22', 'Khăn giấy',             'Khác',     5000, 100,'CON_HANG');
INSERT INTO dich_vu
(ma_dv, ten_dv, loai_dv, don_gia, so_luong_ton, trang_thai)
VALUES
('VIP999', 'Đào k77 UTT', 'Khác', 4000000, 3, 'CON_HANG'),
('VIP666', 'Giảng viên UTT đùi to', 'Khác', 5000000, 0, 'NGUNG_BAN');

-- 1 hóa đơn đang mở mẫu ở B01 (tương ứng trạng thái DANG_CHOI của B01)
INSERT INTO hoa_don (ma_hd, ma_ban, ten_dn, gio_bat_dau, gio_ket_thuc, tien_ban, tien_dv, tong_tien, trang_thai) VALUES
(1, 'B01', 'nv01', NOW() - INTERVAL 45 MINUTE, NULL, 0, 55000, 55000, 'MO');

INSERT INTO ct_hoa_don (ma_hd, ma_dv, so_luong, don_gia) VALUES
(1, 'DV01', 2, 15000),
(1, 'DV05', 1, 25000);

ALTER TABLE ct_hoa_don DROP FOREIGN KEY fk_ct_dv;

ALTER TABLE ct_hoa_don
ADD CONSTRAINT fk_ct_dv
FOREIGN KEY (ma_dv) REFERENCES dich_vu(ma_dv)
ON UPDATE CASCADE;