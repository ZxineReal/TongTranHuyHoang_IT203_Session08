import java.util.Scanner;

public class MiniProject {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        int choice;

        do {
            System.out.println("\n===== QUẢN LÝ SINH VIÊN =====");
            System.out.println("1. Thêm sinh viên mới");
            System.out.println("2. Hiển thị tất cả sinh viên");
            System.out.println("3. Tìm kiếm sinh viên");
            System.out.println("4. Cập nhật thông tin sinh viên");
            System.out.println("5. Xóa sinh viên");
            System.out.println("6. Tính điểm trung bình và xếp loại");
            System.out.println("7. Sắp xếp sinh viên");
            System.out.println("8. Thống kê");
            System.out.println("9. Thoát");
            System.out.print("Chọn chức năng (1-9): ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Mã SV: ");
                    String id = sc.nextLine();
                    if (manager.isDuplicateId(id)) {
                        System.out.println("Mã sinh viên đã tồn tại!");
                        break;
                    }

                    System.out.print("Mời bạn nhập họ và tên: ");
                    String name = sc.nextLine();

                    System.out.print("Mời bạn nhập tuổi: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Mời bạn nhập giới tính: ");
                    String gender = sc.nextLine();

                    System.out.print("Mời bạn nhập điểm Toán: ");
                    double math = sc.nextDouble();
                    System.out.print("Mời bạn nhập điểm Lý: ");
                    double physics = sc.nextDouble();
                    System.out.print("Mời bạn nhập điểm Hóa: ");
                    double chemistry = sc.nextDouble();

                    manager.addStudent(
                            new Student(id, name, age, gender, math, physics, chemistry)
                    );
                    break;
                case 2:
                    manager.showAll();
                    break;
                case 3:
                    System.out.println("1. Tìm theo mã SV");
                    System.out.println("2. Tìm theo tên");
                    System.out.print("Chọn: ");
                    int opt = sc.nextInt();
                    sc.nextLine();

                    if (opt == 1) {
                        System.out.print("Mời bạn nhập mã SV: ");
                        manager.searchById(sc.nextLine());
                    } else {
                        System.out.print("Mời bạn nhập tên cần tìm: ");
                        manager.searchByName(sc.nextLine());
                    }
                    break;
                case 4:
                    System.out.print("Mời bạn nhập mã SV cần cập nhật: ");
                    String uid = sc.nextLine();

                    System.out.print("Mời bạn nhập tên mới: ");
                    String newName = sc.nextLine();

                    System.out.print("Mời bạn nhập tuổi mới: ");
                    int newAge = sc.nextInt();

                    System.out.print("Mời bạn nhập điểm Toán: ");
                    double m = sc.nextDouble();
                    System.out.print("Mời bạn nhập điểm Lý: ");
                    double p = sc.nextDouble();
                    System.out.print("Mời bạn nhập điểm Hóa: ");
                    double c = sc.nextDouble();

                    manager.updateStudent(uid, newName, newAge, m, p, c);
                    break;
                case 5:
                    System.out.print("Mời bạn nhập mã SV cần xóa: ");
                    manager.deleteStudent(sc.nextLine());
                    break;

                /* ===== CASE 6: CALC AVG & RANK ===== */
                case 6:
                    System.out.print("Mời bạn nhập mã sinh viên: ");
                    String sid = sc.nextLine();
                    manager.showAverageAndRank(sid);
                    break;
                case 7:
                    System.out.println("1. Theo điểm TB giảm dần");
                    System.out.println("2. Theo tên A-Z");
                    System.out.print("Chọn: ");
                    int sort = sc.nextInt();

                    if (sort == 1) {
                        manager.sortByAvgDesc();
                    } else if (sort == 2) {
                        manager.sortByNameAZ();
                    }else {
                        System.out.println("lựa chọn k hợp lệ");
                    }
                    break;
                case 8:
                    manager.statistic();
                    break;
                case 9:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 9);
    }
}