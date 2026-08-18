package vn.edu.rikkei.session04.ex04;

import java.util.Arrays;
import java.util.Scanner;

public class LibraryIsbnBinarySearch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] isbnList = {101, 105, 110, 125, 140, 155, 170, 188, 195, 200};

        System.out.println("--- HỆ THỐNG TRA CỨU SÁCH ISBN THƯ VIỆN QUỐC GIA ---");
        System.out.println("Danh mục ISBN: " + Arrays.toString(isbnList));
        System.out.print("Nhập mã ISBN cần tra cứu: ");
        int targetIsbn = scanner.nextInt();

        int left = 0;
        int right = isbnList.length - 1;
        int foundIndex = -1;
        int steps = 0;

        while (left <= right) {
            steps++;
            int mid = left + (right - left) / 2;

            if (isbnList[mid] == targetIsbn) {
                foundIndex = mid;
                break;
            } else if (isbnList[mid] < targetIsbn) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        String status;
        String location;

        if (foundIndex != -1) {
            status = "TÌM THẤY TRÊN KỆ SÁCH";
            location = String.format("Kệ số #%d (Index %d)", foundIndex, foundIndex);
        } else {
            status = "KHÔNG TÌM THẤY";
            location = "N/A";
        }
        
        System.out.println("\n+-------------------------------------------------+");
        System.out.println("|           KẾT QUẢ TRA CỨU NHỊ PHÂN ISBN         |");
        System.out.println("+-------------------------------------------------+");
        System.out.printf("| %-19s %-25d |\n", "Mã ISBN tra cứu:", targetIsbn);
        System.out.printf("| %-19s %-25s |\n", "Trạng thái:", status);
        System.out.printf("| %-19s %-25s |\n", "Vị trí lưu trữ:", location);
        System.out.printf("| %-19s Hoàn thành sau %d bước chia đôi|\n", "Hiệu năng tìm kiếm:", steps);
        System.out.println("+-------------------------------------------------+");

        scanner.close();
    }
}
