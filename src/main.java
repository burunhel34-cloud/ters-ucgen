import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


                System.out.print("ilk degeri giriniz : ");
                int a = input.nextInt();

                System.out.print("ikinci degeri giriniz : ");
                int b = input.nextInt();

                int ilksayi = a;
                int ikincisayi = b;

                while (b != 0) {
                    int gecici = b;
                    b = a % b;
                    a = gecici;
                }

                int ebob = a;
                int ekok = (ilksayi * ikincisayi) / ebob;

                System.out.println("EBOB : " + ebob);
                System.out.println("EKOK : " + ekok);







    }
}