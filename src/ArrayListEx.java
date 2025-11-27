import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ArrayListEx {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("moi ban nhap so luong phan tu: ");
        int n = scanner.nextInt();

        ArrayList<Integer> numbers = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            numbers.add(scanner.nextInt());
        }
        for(int number: numbers) {
            System.out.println(number);
        }
        // B1: Dem so lan xuat hien cua 1 phan tu bat ky trong mang
        // input:
        // + n: so luong phan tu cua mang
        // ArrayList
        // number: tim so lan xuat hien numer trong mang
        // output: so lan xuat hien cua number
        // process:
        // + count = 0 => dem so lan xuat hien cua number
        // + duyet mang
        //  * neu phan tu thu i == number => count++
        // + if count == 0 => khong co phan tu number trong mang
        // + else => in ra so lan xuat hien phan tu number

        int count = 0;
        System.out.println("Moi ban nhap phan tu can dem");
        int number = scanner.nextInt();
        for(int num: numbers) {
            if(num == number) {
                count++;
            }
        }
        if(count == 0) {
            System.out.println("Khong co phan tu " + number + " trong mang ");
        } else {
            System.out.println("So lan xuat hien la: " + count);
        }

        // B2: tim maximum, minimum trong mang
//        int[] test = {1,2,3,4};
        int maximum = Collections.max(numbers);
        int minimum = Collections.min(numbers);
//        sap xep array theo thu tu co the la tang dan hoac la giam dan
        Collections.sort(numbers);
        Collections.sort(numbers, Collections.reverseOrder());

//        dao nguoc array
        Collections.reverse(numbers);

//        remove phan tu trong array
//        + remove theo index
        numbers.remove(1);
//        + remove theo value
        numbers.remove(Integer.valueOf(2));




    }
}
