package minggu5;
import java.util.Scanner;
public class MainFaktorial16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("masukkan angka: ");
        int angka = sc.nextInt();
        Faktorial16 fk = new Faktorial16();
        System.out.println("Faktorial Brute Force =" + fk.faktorial16BF(angka));
        System.out.println("Faktorial divide conQuer: " + fk.faktorial16DC(angka));
    }
}
