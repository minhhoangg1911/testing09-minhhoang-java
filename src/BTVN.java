import java.util.Arrays;


public class BTVN {
//    Bai 1
    public static int sumEven(int[] arr) {
        if(arr == null || arr.length == 0) {
            return 0;
        }
        int sum = 0;
        for(int num: arr) {
            if(num % 2 == 0) {
                sum += num;
            }
        }
        return sum;

    }

//    Bai 2 Xóa Nguyên Âm Trong Chuỗi

    public static String removeVowels(String str) {
        String result = ""; // lưu chuỗi sau khi xóa nguyên âm

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            // Kiểm tra nguyên âm chữ thường và chữ hoa
            if (c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u' &&
                    c != 'A' && c != 'E' && c != 'I' && c != 'O' && c != 'U') {
                result = result + c; // thêm ký tự nếu không phải nguyên âm
            }
        }

        return result;
    }


//    Bai 3 tính thuế

    public static double calculateTax(double income) {
        double tax = 0;

        if (income <= 5) {
            tax = income * 0.05;
        } else if (income <= 10) {
            tax = 5 * 0.05 + (income - 5) * 0.10;
        } else if (income <= 18) {
            tax = 5 * 0.05 + 5 * 0.10 + (income - 10) * 0.15;
        } else if (income <= 32) {
            tax = 5 * 0.05 + 5 * 0.10 + 8 * 0.15 + (income - 18) * 0.20;
        } else if (income <= 52) {
            tax = 5 * 0.05 + 5 * 0.10 + 8 * 0.15 + 14 * 0.20 + (income - 32) * 0.25;
        } else if (income <= 80) {
            tax = 5 * 0.05 + 5 * 0.10 + 8 * 0.15 + 14 * 0.20 + 20 * 0.25 + (income - 52) * 0.30;
        } else {
            tax = 5 * 0.05 + 5 * 0.10 + 8 * 0.15 + 14 * 0.20 + 20 * 0.25 + 28 * 0.30 + (income - 80) * 0.35;
        }

        return tax;
    }

    //    Bai 4 Đếm số từ trong một chuỗi
    public static int  countString (String str){

        String[] words = str.split("\\s+");
        return words.length;

    }


    public static void main(String[] args) {
//        Bai 1
        System.out.println("Bai 1: Tinh tong cac so chan ");
        int[] arrBai1 = {3, 2 , 5 , 10};
        int resultB1 = sumEven(arrBai1);
        System.out.println(resultB1);



//        Bai 2
        System.out.println("Bai 2: Xoa nguyen am trong chuoi");
        String input = "Cybersoft";
        String result = removeVowels(input);
        System.out.println(result); // Output: Cbrsft



//        Bai 3
        System.out.println("Bai 3 Tinh Thue");
        double income = 5.0; // triệu đồng
        double tax = calculateTax(income);
        System.out.printf("Thu nhập: %.2f triệu đồng\n", income);
        System.out.printf("Số thuế phải trả: %.2f triệu đồng\n", tax);

//        Bai 4

        System.out.println("Bai 4: Dem so tu trong chuoi ");
        String inputB4 = "Học Java cơ bản Testing 09";
        int resultB4 = countString(inputB4);
        System.out.println("Số từ trong chuỗi: " + resultB4);


    }
}
