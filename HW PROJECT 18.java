/*
 * HW PROJECT 18
 * 1. Kullanıcıdan pozitif bir tam sayı al.
 * 2. Bölenlerin toplamını tutacak bir değişkeni 0 olarak başlat.
 * 3. 1'den sayının yarısına kadar olan tüm tam sayıları döngü ile kontrol et ve sayıyı kalansız bölenleri toplama ekle.
 * 4. Döngü bittiğinde elde edilen bölenler toplamını sayının kendisiyle karşılaştır.
 * 5. Toplam sayıya eşitse Mükemmel, sayıdan büyükse Zengin, küçükse Eksik sayı olduğunu ekrana yazdır.
 */

import java.util.Scanner;

public class HWProject6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Pozitif bir tam sayı giriniz: ");
        int sayi = input.nextInt();

        int bolenToplami = 0;

        for (int i = 1; i <= sayi / 2; i++) {
            if (sayi % i == 0) {
                bolenToplami += i;
            }
        }

        if (bolenToplami == sayi) {
            System.out.println(sayi + " bir Mükemmel sayıdır. (Bölenler toplamı: " + bolenToplami + ")");
        } else if (bolenToplami > sayi) {
            System.out.println(sayi + " bir Zengin (Abundant) sayıdır. (Bölenler toplamı: " + bolenToplami + ")");
        } else {
            System.out.println(sayi + " bir Eksik (Deficient) sayıdır. (Bölenler toplamı: " + bolenToplami + ")");
        }

        input.close();
    }
}
