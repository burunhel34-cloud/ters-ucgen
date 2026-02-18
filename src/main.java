import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("bir sayi giriniz :");
        int birsayi = input.nextInt();
        int dongu = 1, toplam = 0;

        while (dongu <= birsayi/2) {
            if (birsayi % dongu == 0) {
                toplam += dongu;
            }
            dongu++;
        } if (toplam == birsayi) {
            System.out.println("girdginiz sayi bir mukemmel sayidir");
        } else {
            System.out.println("girdginiz sayi mukemmel sayi degildir");
        }



    }
}