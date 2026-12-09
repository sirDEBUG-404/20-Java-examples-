/*
 * HW PROJECT 20
 * 1. Kullanıcıdan başlangıç ve bitiş olmak üzere iki pozitif tam sayı al.
 * 2. Dış döngü ile aralıktaki her sayıyı ele al ve geçici değişkene kopyalayarak faktöriyel toplamını 0 olarak başlat.
 * 3. Orta döngü ile sayının her bir basamağını ayıkla ve en içteki döngü ile o rakamın faktöriyelini hesaplayıp toplama ekle.
 * 4. Elde edilen toplam sayının kendisine eşitse Güçlü Sayı olarak ekrana yazdır, genel toplama ekle ve sayacı artır.
 * 5. Tüm aralık bittiğinde bulunan Güçlü Sayı adedini, toplamını ve ortalamasını ekrana yazdır.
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
        long genelToplam = 0;

        for (int sayi = baslangic; sayi <= bitis; sayi++) {
            if (sayi < 1) {
                continue;
            }

            int gecici = sayi;
            long faktoriyelToplami = 0;

            while (gecici > 0) {
                int rakam = gecici % 10;
                long faktoriyel = 1;

                for (int i = 1; i <= rakam; i++) {
                    faktoriyel *= i;
                }

                faktoriyelToplami += faktoriyel;
                gecici /= 10;
            }

            if (faktoriyelToplami == sayi) {
                System.out.print(sayi + " ");
                genelToplam += sayi;
                adet++;
            }
        }

        System.out.println("\nBulunan güçlü sayı adedi: " + adet);
        System.out.println("Güçlü sayıların toplamı: " + genelToplam);

        if (adet > 0) {
            double ortalama = (double) genelToplam / adet;
            System.out.println("Güçlü sayıların ortalaması: " + ortalama);
        }

        input.close();
    }
}
