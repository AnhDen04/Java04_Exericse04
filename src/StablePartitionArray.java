import java.util.Scanner;

public class StablePartitionArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Khai báo mảng
        System.out.print("Nhập số lượng phần tử của mảng: ");
        int size = Integer.parseInt(scanner.nextLine());

        // Bắt lỗi
        if (size == 0) {
            System.out.println("Mảng không có phần tử");
            return;
        }

        int[] numbers = new int[size];

        // 2. Nhập giá trị
        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.printf("Phần tử thứ %d: ", i + 1);
            numbers[i] = Integer.parseInt(scanner.nextLine());
        }

        // 3. Tách chẵn lẻ giữ nguyên thứ tự
        int[] resultArray = new int[numbers.length];
        int insertIndex = 0;

        // Lấy các số chẵn
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                resultArray[insertIndex] = numbers[i];
                insertIndex++;
            }
        }

        // Lấy các số lẻ
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 != 0) {
                resultArray[insertIndex] = numbers[i];
                insertIndex++;
            }
        }

        // 4. In kết quả
        System.out.println("Mảng sau khi sắp xếp:");
        for (int i = 0; i < resultArray.length; i++) {
            System.out.printf("%d ", resultArray[i]);
        }
        System.out.println();
    }
}