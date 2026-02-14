import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int kacsayi = 0;
        int kackeredondugu, girilensayilar, enbuyuksayi=0, enkucuksayi=0, soutsayisi = 1;

        System.out.print("Kac tane sayi gireceksiniz :");
        kackeredondugu = input.nextInt();

        while (kacsayi < kackeredondugu) {
            System.out.print(soutsayisi+"." + "sayiyi giriniz :");
            girilensayilar = input.nextInt();
            soutsayisi++;

            if (kacsayi == 0) {
                enbuyuksayi = girilensayilar;
                enkucuksayi = girilensayilar;
            } else {

                if (girilensayilar > enbuyuksayi) {
                    enbuyuksayi = girilensayilar;
                }
                if (girilensayilar < enkucuksayi) {
                    enkucuksayi = girilensayilar;
                }
            }
            kacsayi++;
        }
        System.out.println(enbuyuksayi);
        System.out.println(enkucuksayi);



    }
}