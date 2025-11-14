import java.util.Locale;
import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] agrs) {
        // println (print and line): in ra ngoai man hinh va xuong dong
        System.out.println("Hello World");

        System.out.println("Hello" +  "Testing 09");

//      1. Khai bao bien
        int number1 = 10;
        int number2 = 20;

        float number3 = 3.5f;
        double number4 = 7.0f;

        String string1 = "hello";
        String string2 = "World";

        boolean bool1 = true;
        boolean bool2 = false;
        System.out.println(number1);

//      Nhap gia tri tu ban phim
//      => Scanner
//      Khai bao doi tuong
        Scanner scanner =  new Scanner(System.in);
        scanner.useLocale(Locale.US);
//        System.out.println("Please enter a number: ");
//        int number6 = scanner.nextInt();
//        System.out.println("So ban nhap la " + number6);
//        System.out.println("Moi ban nhap so thuc");
//        float number7 = scanner.nextFloat();
//        System.out.println("So thuc ban nhap la " + number7);

        System.out.println("Moi ban nhap chuoi");
        String string9 = scanner.nextLine();
        System.out.println("Chuoi ban nhap la: " + string9);
    }
}
