import java.util.Scanner;

public class ArrayLoop {
//    viet ham tinh tong 2 so nguyen
    public static int sum2number(int number1, int number2){
        int sum = 0;
        sum = number1 + number2;
        return sum;

    }

//    tinh tong cac so trong mang so nguyen
//    ham nay co bao nhieu tham so ?
//    => array cac so nguyen
//    ham nay co kieu du lieu nao ?
//    int
    public static int sumArray(int[] array){
        int sum = 0;
        for(int number: array){
            sum += number;
        }
        return sum;
    }


    public static void main(String[] args) {
        int number1 = 10;
        int number2 = 20;
        int sum = sum2number(number1, number2);
        System.out.println(sum);


        int[] array = {2, 6, 1, 7, 10 };
        int sumArray = sumArray(array);
        System.out.println(sumArray);







//        if (income <= 0) {
//            return 0;
//        } else if (income <= 5) {
//            tax = income * 0.05;
//        } else if (income <= 10) {
//            tax = 5 * 0.05 + (income - 5) * 0.10;
//        } else if (income <= 18) {
//            tax = 5 * 0.05 + 5 * 0.10 + (income - 10) * 0.15;
//        } else if (income <= 32) {
//            tax = 5 * 0.05 + 5 * 0.10 + 8 * 0.15 + (income - 18) * 0.20;
//        } else if (income <= 52) {
//            tax = 5 * 0.05 + 5 * 0.10 + 8 * 0.15 + 14 * 0.20 + (income - 32) * 0.25;
//        } else if (income <= 80) {
//            tax = 5 * 0.05 + 5 * 0.10 + 8 * 0.15 + 14 * 0.20 + 20 * 0.25 + (income - 52) * 0.30;
//        } else {
//            tax = 5 * 0.05 + 5 * 0.10 + 8 * 0.15 + 14 * 0.20 + 20 * 0.25 + 28 * 0.30 + (income - 80) * 0.35;
//        }



//        Scanner scanner = new Scanner(System.in);
//        // Nhap so phan tu cua mang
//        // array chua phan tu
////        ------------
//        System.out.println("Nhap so uong phan tu: ");
//        int n = scanner.nextInt();
//        int[] listInt = new int[n];
//
//
////        -------------
////        => move sang ham nhap
//
////      viet ham
////        B1: khong de logic lien quan toi nhap, xuat vao ham co ket qua tra ve
//
//
////        -----------------
////        xac dinh tham so truyen vao cho ham tinh tong
////        tham so: 2 so integer
////        datatype ham: int
////        process
//
//        int sum = 0;
//        // Nhap so nguyen vao trong listInt
//        for(int i = 0; i < n; i++){
////         listInt[i]: phan tu thu i trong array
////         listInt[i] = scanner.nextInt();
//        // nhap so nguyen tu ban phim va gan vao phan tu thu i cua array
//            listInt[i] = scanner.nextInt();
//            sum += listInt[i];
//        }
////        --------------
////        => move sang ham tinh tong
//
////        --------------
//        // in list integer
////        for(int i = 0; i < n; i++) {
////            System.out.println(listInt[i]);
////        }
////        System.out.println("Tong cac so trong mang la: " + sum);
////        --------------
////        => ham xuat
//        // B2 co phan qua
//        // Tim so maximum va minimum trong mang
//
//        for(int i = 0; i < n; i++) {
//            System.out.println(listInt[i]);
//        }
//
//        int max = listInt[0];
//        int min = listInt[0];
//
//        for(int i = 1; i < n; i++) {
//            listInt[i] = scanner.nextInt();
//
//            if(listInt[i] > max) {
//                max = listInt[i];
//            }
//
//            if(listInt[i] < min) {
//                min = listInt[i];
//            }
//        }
//        // B3 dem so luong chan, le trong mang
//        int countChan = 0;
//        int countLe = 0;
//        for(int i = 0; i < n; i++) {
//            if(listInt[i] % 2 == 0) {
//                countChan++;
//            } else {
//                countLe++;
//            }
//        }
//



    }
}

