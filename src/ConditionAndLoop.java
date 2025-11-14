import java.util.Scanner;

public class ConditionAndLoop {
//    Bai1: nhap so nguyen tu ban phim. Kiem tra so do la so han hay le
//    input: so nguyen nhap tu ban phim => scanner
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
//       System.out.println("Moi ban nhap so nguyen: ");
//       int number1 = scanner.nextInt();
//       if(number1 % 2 == 0) {
//           System.out.println("So " + number1 + " La so chan" );
//       } else {
//           System.out.println("So" + number1 + " La so le");
//       }

//        System.out.println("Moi ban nhap so nguyen: ");
//       int number2 = scanner.nextInt();
//       if(number2 == 0){
//            System.out.println(number2 + " la so 0");
//       } else if(number2 > 0) {
//            System.out.println(number2 + " la so duong");
//       } else {
//            System.out.println(number2 + " La so am");
//       }
//        System.out.println("Moi ban nhap so thu nhat: ");
//        int number2 = scanner.nextInt();
//        System.out.println("Moi ban nhap so thu hai: ");
//        int number3 = scanner.nextInt();
//        System.out.println("Moi ban nhap so thu ba: ");
//        int number4 = scanner.nextInt();
//        int maximum = number2;
//        if(number3 > maximum){
//            maximum = number3;
//        }
//        if (number4 > maximum) {
//            maximum = number4;
//        }
//        System.out.println("So " + maximum + " La so lon nhat");

//        Bai4: Tinh tien taxi
//        input: so km (float, double)
//        System.out.println(" Nhap so km ");
//        float km = scanner.nextFloat();
//        int tienTaxi = 0;
//        if(0.0f < km && km <= 1.0f) {
//            tienTaxi = tienTaxi + 15000;
//        } else {
//            int soKmConLai = (int)Math.ceil(km - 1);
//            tienTaxi = 15000 + soKmConLai * 12000;
//        }
//        System.out.println("Tien taxi la: " + tienTaxi);

//        Vong lap (loop)
//        B1: Tinh tong tu 1 -> 100
//        int sum = 0;
//        for(int iterator = 1; iterator <= 3; iterator++){
//            sum = sum + iterator;
//        }
//        System.out.println("Sum: " + sum);

//        B2: tinh tong so chan tu 1 -> 100
//        int sum = 0;
//        for(int i = 1; i <= 6; i++){
//            if(i % 2 == 0) {
//                sum += i;
//            }
//        }
//        System.out.println("Tong so chan la: " + sum);
//        B3: in bang cuu chuong
        System.out.println("Nhap n la so bang cuu chuong: ");
        int number = scanner.nextInt();
        int sum = 1;
        for(int i = 1; i <= 10; i++) {
            System.out.println("5 * " + i + " = " + number * i);
        }



    }
}


