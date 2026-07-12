package practice;

import java.util.ArrayList;
import java.util.Scanner;

class Product {
    private int id;
    private String name;
    private double price;
    private static int AUTO_ID = 1;
    private final String WAREHOUSE_CODE = "KHO-01";

    public Product() {
        this.id = AUTO_ID;
        AUTO_ID++;
    }

    public Product(String name, double price) {
        this.id = AUTO_ID;
        AUTO_ID++;

        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public static int getTotalProducts() {
        return AUTO_ID - 1;
    }

    public void input(Scanner scanner) {
        System.out.print("Nhập tên sản phẩm: ");
        this.name = scanner.nextLine();

        System.out.print("Nhập giá sản phẩm: ");
        this.price = scanner.nextDouble();
        scanner.nextLine();
    }

    public void print() {
        System.out.println("Kho: " + this.WAREHOUSE_CODE + " | ID: " + this.id + " | Tên: " + this.name + " | Giá: " + this.price);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Product> listProduct = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n===== MENU SẢN PHẨM =====");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. In danh sách sản phẩm");
            System.out.println("3. Tìm sản phẩm theo khoảng giá");
            System.out.println("4. Thống kê số sản phẩm đã tạo");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = scanner.nextInt();
            scanner.nextLine();
            System.out.println();

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sản phẩm muốn thêm: ");
                    int n = scanner.nextInt();
                    scanner.nextLine();

                    for (int i = 0; i < n; i++) {
                        System.out.println("\n--- Nhập sản phẩm thứ " + (i + 1) + " ---");
                        Product p = new Product();
                        p.input(scanner);
                        listProduct.add(p);
                    }
                    System.out.println("\n=> Đã thêm thành công!");
                    break;

                case 2:
                    if (listProduct.isEmpty()) {
                        System.out.println("Kho hàng trống! Vui lòng thêm sản phẩm trước.");
                    } else {
                        System.out.println("--- DANH SÁCH SẢN PHẨM TRONG KHO ---");
                        for (Product p : listProduct) {
                            p.print();
                        }
                    }
                    break;

                case 3:
                    if (listProduct.isEmpty()) {
                        System.out.println("Kho hàng trống!");
                    } else {
                        System.out.print("Nhập giá tối thiểu (Min): ");
                        double minPrice = scanner.nextDouble();
                        System.out.print("Nhập giá tối đa (Max): ");
                        double maxPrice = scanner.nextDouble();
                        scanner.nextLine(); // Xóa bộ nhớ đệm

                        System.out.println("\n--- KẾT QUẢ TÌM KIẾM TRONG KHOẢNG GIÁ ---");
                        boolean found = false;
                        for (Product p : listProduct) {
                            if (p.getPrice() >= minPrice && p.getPrice() <= maxPrice) {
                                p.print();
                                found = true;
                            }
                        }
                        if (!found) {
                            System.out.println("Không có sản phẩm nào nằm trong khoảng giá này.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Tổng số sản phẩm đã được khởi tạo trong hệ thống: " + Product.getTotalProducts());
                    break;

                case 0:
                    System.out.println("Đang thoát chương trình... Tạm biệt!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
        } while (choice != 0);

        scanner.close();
    }
}