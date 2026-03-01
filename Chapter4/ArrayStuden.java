/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Chapter4;

/**
 *
 * @author Riaic
 */

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

class Student {
    int id;
    String name;
    double gpa;

    public Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %-10s | GPA: %.1f", id, name, gpa);
    }
}

public class ArrayStuden {
    public static void main(String[] args) {
        // 1. Khởi tạo mảng có sức chứa 5 phần tử
        
        //hãy khởi tạo mảng đối tượng có n phần tử từ người dùng
//        Student[] list = new Student[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số lượng sinh viên: ");
        int n = Integer.parseInt(sc.nextLine());
        Student[] list = new Student[n];
        int count = 0;

        System.out.println("--- 1. Thêm mới (Add) ---");
        //thêm các thuộc tính của đối tượng từ người dùng
        
//        list[count++] = new Student(101, "An", 3.5);
//        list[count++] = new Student(102, "Bình", 3.9);
//        list[count++] = new Student(103, "Chi", 3.2);
//        list[count++] = new Student(104, "Dũng", 3.7);
        
        for(int i = 0; i < n; i++){
            System.out.println("Nhập sinh viên thứ " + ( i + 1) + " : ");
            
            System.out.print("Nhập ID: ");
            int id = Integer.parseInt(sc.nextLine());
            
            System.out.print("Nhập tên");
            String name = sc.nextLine();
            
            System.out.print("Nhập GPA: ");
            double gpa = Double.parseDouble(sc.nextLine());
            list[count++] = new Student(id, name ,gpa);
        }
        System.out.println("Danh sách sau khi nhập");
        showAll(list);
        

        System.out.println("\n--- 2. Cập nhật (Update) ---");
        // Cập nhật tên của sinh viên có ID 102 thành "Bình An"
//        for (int i = 0; i < count; i++) {
//            if (list[i].id == 102) {
//                list[i].name = "Bình An";
//                break;
//            }
//        }
        
        System.out.print("Nhập ID sinh viên cần đổi tên: ");
        int updateId = Integer.parseInt(sc.nextLine());
        for(int i = 0; i < count;i++){
            if(list[i].id == updateId){
                System.out.println("Nhập tên mới: ");
                list[i].name = sc.nextLine();
            }
        }
        showAll(list);

        System.out.println("\n--- 3. Tìm kiếm (Find) ---");
//        int searchId = 103;
        System.out.print("Nhập ID cần tìm: ");
        int searchId = Integer.parseInt(sc.nextLine());
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (list[i].id == searchId) {
                System.out.println("Tìm thấy: " + list[i]);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Không tìm thấy sinh viên ID: " + searchId);

        System.out.println("\n--- 4. Sắp xếp theo GPA giảm dần (Sort) ---");
        // Sắp xếp mảng (chỉ xét các phần tử non-null)
        Arrays.sort(list, 0, count, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Double.compare(s2.gpa, s1.gpa);
            }
        });
        showAll(list);

        System.out.println("\n--- 5. Xóa (Remove) ---");
        // Xóa sinh viên có ID 101 bằng cách dịch chuyển mảng
//        int removeId = 101;
        System.out.print("Nhập ID cần xóa: ");
        int removeId = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < count; i++) {
            if (list[i].id == removeId) {
                // Dịch chuyển các phần tử phía sau lên trước
                for (int j = i; j < count - 1; j++) {
                    list[j] = list[j + 1];
                }
                list[count - 1] = null; // Xóa phần tử cuối thừa ra
                count--;
                System.out.println("Đã xóa ID " + removeId);
                break;
            }
        }
        showAll(list);
    }

    // Hàm phụ trợ để in danh sách
    public static void showAll(Student[] arr) {
        for (Student s : arr) {
            if (s != null) System.out.println(s);
        }
    }
}

