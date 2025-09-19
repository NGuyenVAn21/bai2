import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ===== Lớp cha =====
class CanBo {
    private String hoTen;
    private String ngaySinh;
    private String gioiTinh;
    private String diaChi;

    public CanBo() {}

    public CanBo(String hoTen, String ngaySinh, String gioiTinh, String diaChi) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.diaChi = diaChi;
    }

    // getter và setter
    public String getHoTen() {
        return hoTen;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }
    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }
    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getDiaChi() {
        return diaChi;
    }
    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public void hienThi() {
        System.out.println("Họ tên: " + hoTen);
        System.out.println("Ngày sinh: " + ngaySinh);
        System.out.println("Giới tính: " + gioiTinh);
        System.out.println("Địa chỉ: " + diaChi);
    }
}

// ===== Công nhân =====
class CongNhan extends CanBo {
    private String bac;

    public CongNhan(String hoTen, String ngaySinh, String gioiTinh, String diaChi, String bac) {
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.bac = bac;
    }

    public String getBac() {
        return bac;
    }
    public void setBac(String bac) {
        this.bac = bac;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Bậc công nhân: " + bac);
    }
}

// ===== Kỹ sư =====
class KySu extends CanBo {
    private String nganhDaoTao;

    public KySu(String hoTen, String ngaySinh, String gioiTinh, String diaChi, String nganhDaoTao) {
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.nganhDaoTao = nganhDaoTao;
    }

    public String getNganhDaoTao() {
        return nganhDaoTao;
    }
    public void setNganhDaoTao(String nganhDaoTao) {
        this.nganhDaoTao = nganhDaoTao;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Ngành đào tạo: " + nganhDaoTao);
    }
}

// ===== Nhân viên =====
class NhanVien extends CanBo {
    private String congViec;

    public NhanVien(String hoTen, String ngaySinh, String gioiTinh, String diaChi, String congViec) {
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.congViec = congViec;
    }

    public String getCongViec() {
        return congViec;
    }
    public void setCongViec(String congViec) {
        this.congViec = congViec;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Công việc: " + congViec);
    }
}

// ===== Quản lý cán bộ =====
class QLCB {
    private List<CanBo> danhSach248 = new ArrayList<>();
    private Scanner sc248 = new Scanner(System.in);

    // Nhập thông tin mới cho cán bộ
    public void nhapCanBo248() {
        System.out.println("Chọn loại cán bộ (1-Công nhân, 2-Kỹ sư, 3-Nhân viên): ");
        int chon = Integer.parseInt(sc248.nextLine());

        System.out.print("Nhập họ tên: ");
        String hoTen = sc248.nextLine();
        System.out.print("Nhập ngày sinh: ");
        String ngaySinh = sc248.nextLine();
        System.out.print("Nhập giới tính: ");
        String gioiTinh = sc248.nextLine();
        System.out.print("Nhập địa chỉ: ");
        String diaChi = sc248.nextLine();

        switch (chon) {
            case 1:
                System.out.print("Nhập bậc công nhân: ");
                String bac = sc248.nextLine();
                danhSach248.add(new CongNhan(hoTen, ngaySinh, gioiTinh, diaChi, bac));
                break;
            case 2:
                System.out.print("Nhập ngành đào tạo: ");
                String nganh = sc248.nextLine();
                danhSach248.add(new KySu(hoTen, ngaySinh, gioiTinh, diaChi, nganh));
                break;
            case 3:
                System.out.print("Nhập công việc: ");
                String cv = sc248.nextLine();
                danhSach248.add(new NhanVien(hoTen, ngaySinh, gioiTinh, diaChi, cv));
                break;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
        }
    }

    // Tìm kiếm theo họ tên
    public void timKiem248(String ten) {
        boolean timThay = false;
        for (CanBo cb248 : danhSach248) {
            if (cb248.getHoTen().equalsIgnoreCase(ten)) {
                cb248.hienThi();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Không tìm thấy cán bộ tên: " + ten);
        }
    }
}

// ===== Chương trình chính =====
public class Main {
    public static void main(String[] args) {
        QLCB qlcb248 = new QLCB();
        Scanner sc248 = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Nhập cán bộ mới");
            System.out.println("2. Tìm kiếm theo họ tên");
            System.out.println("3. Thoát");
            System.out.print("Chọn: ");
            int chon = Integer.parseInt(sc248.nextLine());

            switch (chon) {
                case 1:
                    qlcb248.nhapCanBo248();
                    break;
                case 2:
                    System.out.print("Nhập họ tên cần tìm: ");
                    String ten = sc248.nextLine();
                    qlcb248.timKiem248(ten);
                    break;
                case 3:
                    System.out.println("Kết thúc chương trình.");
                    return;
                default:
                    System.out.println("Chọn sai, vui lòng nhập lại!");
            }
        }
    }
}
