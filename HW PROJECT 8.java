/*
 * HW PROJECT 6
 * 1. Kullanıcıdan başlangıç ve bitiş olmak üzere iki pozitif tam sayı al.
 * 2. Dış döngü ile başlangıçtan bitişe kadar her sayıyı tek tek ele al.
 * 3. Birinci iç döngü ile sayının kaç basamaklı olduğunu hesapla.
 * 4. İkinci iç döngü ile sayının her bir rakamının basamak sayısı kadar kuvvetini (üs alma) hesaplayıp topla.
 * 5. Elde edilen toplam sayının kendisine eşitse (Armstrong sayısı) ekrana yazdır ve sayacı artır.
 */

import java.util.Scanner;

public class HWProject6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Başlangıç sayısını giriniz: ");
        int baslangic = input.nextInt();

        System.out.print("Bitiş sayısını giriniz: ");
        int bitis = input.nextInt();

        int adet = 0;

        for (int sayi = baslangic; sayi <= bitis; sayi++) {
            int gecici = sayi;
            int basamakSayisi = 0;

            while (gecici > 0) {
                basamakSayisi++;
                gecici /= 10;
            }

            gecici = sayi;
            int toplam = 0;

            while (gecici > 0) {
                int rakam = gecici % 10;
                int usDegeri = 1;

                for (int i = 0; i < basamakSayisi; i++) {
                    usDegeri *= rakam;
                }

                toplam += usDegeri;
                gecici /= 10;
            }

            if (toplam == sayi) {
                System.out.print(sayi + " ");
                adet++;
            }
        }

        System.out.println("\nToplam Armstrong sayısı adedi: " + adet);
        input.close();
    }
}
