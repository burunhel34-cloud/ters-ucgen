import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int satir, yildiz;

        System.out.print("basamak sayisini belirleyiniz :");
        int basamak = input.nextInt();

        for (int i = basamak; i >= 1; i-- ) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}