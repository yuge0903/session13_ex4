import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        OrderManager manager = new OrderManager();

        while (true) {
            System.out.println("\n******************** MENU QUẢN LÝ ĐƠN HÀNG ********************");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Sửa đơn hàng");
            System.out.println("3. Xóa đơn hàng");
            System.out.println("4. Hiển thị danh sách đơn hàng");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn:\n");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    String id = getNonEmptyInput("Nhập mã đơn hàng:");
                    String customerName = getNonEmptyInput("Nhập tên khách hàng:");
                    manager.add(new Order(id, customerName));
                    break;

                case "2":
                    manager.display();
                    if (!manager.isEmpty()) {
                        System.out.println("Nhập mã đơn hàng cần sửa:");
                        String editId = scanner.nextLine().trim();
                        int indexToEdit = manager.findIndexById(editId);

                        if (indexToEdit != -1) {
                            String newCustomerName = getNonEmptyInput("Nhập tên khách hàng mới:");
                            manager.update(indexToEdit, new Order(editId, newCustomerName));
                        } else {
                            System.out.println("Không tìm thấy đơn hàng nào có id = " + editId);
                        }
                    }
                    break;

                case "3":
                    manager.display();
                    if (!manager.isEmpty()) {
                        System.out.println("Nhập mã đơn hàng cần xóa:");
                        String deleteId = scanner.nextLine().trim();
                        int indexToDelete = manager.findIndexById(deleteId);

                        if (indexToDelete != -1) {
                            manager.delete(indexToDelete);
                        } else {
                            System.out.println("Không tìm thấy đơn hàng nào có id = " + deleteId);
                        }
                    }
                    break;

                case "4":
                    manager.display();
                    break;

                case "5":
                    System.out.println("Đã thoát chương trình.");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại.");
            }
        }
    }

    private static String getNonEmptyInput(String prompt) {
        String input;
        while (true) {
            System.out.println(prompt);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("\nVui lòng ko để trống !");
        }
    }
}