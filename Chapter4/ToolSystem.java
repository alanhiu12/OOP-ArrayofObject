/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Chapter4;

/**
 *
 * @author halo4
 */
class Tool {
    int id;
    String name;
    boolean isAvailable;

    public Tool(int id, String name) {
        this.id = id;
        this.name = name;
        this.isAvailable = true; // Mặc định đồ mới nhập kho sẽ sẵn sàng
    }

    @Override
    public String toString() {
        String status = isAvailable ? "[Sẵn sàng]" : "[Đã cho mượn]";
        return String.format("ID: %-4d | Tên: %-15s | Trạng thái: %s", id, name, status);
    }
}

public class ToolSystem {
    static Tool[] list = new Tool[5];
    static int count = 0;

    public static void main(String[] args) {
        // Khởi tạo danh sách dụng cụ
        list[count++] = new Tool(1, "Máy khoan");
        list[count++] = new Tool(2, "Xẻng công trình");
        list[count++] = new Tool(3, "Thang nhôm");
        list[count++] = new Tool(4, "Máy cắt cỏ");

        System.out.println("--- Danh sách ban đầu ---");
        showAvailableTools();

        System.out.println("\n>>> Thực hiện mượn Máy khoan (ID: 1)...");
        borrowTool(1);
        showAvailableTools();

        System.out.println("\n>>> Thử mượn lại Máy khoan (ID: 1)...");
        borrowTool(1);

        System.out.println("\n>>> Thực hiện trả Máy khoan (ID: 1)...");
        returnTool(1);
        showAvailableTools();
    }

    // --- Hàm mượn đồ ---
    public static void borrowTool(int id) {
        for (int i = 0; i < count; i++) {
            if (list[i].id == id) {
                if (list[i].isAvailable) {
                    list[i].isAvailable = false;
                    System.out.println("Thành công: Bạn đã mượn " + list[i].name);
                } else {
                    System.out.println("Lỗi: Dụng cụ '" + list[i].name + "' hiện đang được người khác mượn.");
                }
                return;
            }
        }
        System.out.println("Lỗi: Không tìm thấy dụng cụ ID " + id);
    }

    // --- Hàm trả đồ ---
    public static void returnTool(int id) {
        for (int i = 0; i < count; i++) {
            if (list[i].id == id) {
                list[i].isAvailable = true;
                System.out.println("Thành công: Đã trả lại " + list[i].name);
                return;
            }
        }
        System.out.println("Lỗi: ID dụng cụ không hợp lệ.");
    }

    // --- Hàm in danh sách dụng cụ đang SẴN SÀNG ---
    public static void showAvailableTools() {
        System.out.println("=== CÁC DỤNG CỤ ĐANG CÓ SẴN ===");
        boolean hasAny = false;
        for (int i = 0; i < count; i++) {
            if (list[i].isAvailable) {
                System.out.println(list[i]);
                hasAny = true;
            }
        }
        if (!hasAny) {
            System.out.println("(Trống - Tất cả dụng cụ đã được mượn)");
        }
        System.out.println("-------------------------------");
    }
}
