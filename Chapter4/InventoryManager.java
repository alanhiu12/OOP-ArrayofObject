/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Chapter4;

import java.util.Scanner;

/**
 *
 * @author halo4
 */
class Item {
    int id;
    String name;
    int quantity;

    public Item(int id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return String.format("ID: %-5d | Tên: %-15s | Số lượng: %-5d", id, name, quantity);
    }
}

public class InventoryManager {
    static Item[] inventory = new Item[100]; // Kho có sức chứa tối đa 100 loại hàng
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Thêm vài món mẫu
        addItem(new Item(1, "Laptop", 10));
        addItem(new Item(2, "Mouse", 50));
        
        System.out.println("--- Trạng thái kho ban đầu ---");
        showInventory();

        // Test: Cộng dồn Laptop (ID 1)
        System.out.println("\n--- Thêm 5 Laptop vào kho (Cộng dồn) ---");
        addItem(new Item(1, "Laptop", 5));
        
        // Test: Xuất kho
        System.out.println("\n--- Xuất kho 12 Mouse ---");
        checkOut(2, 12);

        // Test: Lỗi không đủ hàng
        System.out.println("\n--- Xuất kho 20 Laptop (Trong khi chỉ có 15) ---");
        checkOut(1, 20);

        System.out.println("\n--- Trạng thái kho cuối cùng ---");
        showInventory();
    }

    // --- Hàm addItem: Thêm mới hoặc cộng dồn ---
    public static void addItem(Item newItem) {
        // 1. Kiểm tra xem ID đã tồn tại chưa
        for (int i = 0; i < count; i++) {
            if (inventory[i].id == newItem.id) {
                inventory[i].quantity += newItem.quantity;
                System.out.println("Cập nhật số lượng cho: " + newItem.name);
                return; // Thoát hàm sau khi cộng dồn
            }
        }

        // 2. Nếu chưa tồn tại, thêm mới vào ô trống tiếp theo
        if (count < inventory.length) {
            inventory[count++] = newItem;
            System.out.println("Thêm mới mặt hàng: " + newItem.name);
        } else {
            System.out.println("Lỗi: Kho đã đầy bộ nhớ!");
        }
    }

    // --- Hàm checkOut: Xuất kho ---
    public static void checkOut(int id, int amount) {
        for (int i = 0; i < count; i++) {
            if (inventory[i].id == id) {
                if (inventory[i].quantity >= amount) {
                    inventory[i].quantity -= amount;
                    System.out.println("Xuất kho thành công: " + amount + " đơn vị.");
                } else {
                    System.out.println("Lỗi: Không đủ hàng! (Hiện có: " + inventory[i].quantity + ")");
                }
                return;
            }
        }
        System.out.println("Lỗi: Không tìm thấy sản phẩm có ID " + id);
    }

    public static void showInventory() {
        for (int i = 0; i < count; i++) {
            System.out.println(inventory[i]);
        }
    }
}