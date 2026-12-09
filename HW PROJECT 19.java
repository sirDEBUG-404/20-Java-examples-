/*
 * HW PROJECT 19
 * 1. Kullanıcıdan başlangıç ve bitiş olmak üzere iki pozitif tam sayı al.
 * 2. Dış döngü ile aralıktaki her sayıyı ele al ve geçici bir değişkene kopyalayarak adım sayacını 0 olarak başlat.
 * 3. İç döngü ile geçici sayı 1'e ulaşana kadar; sayı çiftse 2'ye böl, tekse 3 ile çarpıp 1 ekle ve her işlemde adım sayacını artır.
 * 4. Her sayının zinciri tamamlandığında, adım sayısı o ana kadar bulunan en büyük adım sayısından fazlaysa rekor sayıyı, adım sayısını ve ulaşılan en büyük zirve değerini güncelle.
 * 5. Tüm aralık tarandıktan sonra en uzun zinciri üreten sayıyı, toplam adım sayısını ve ulaşılan zirve değerini ekrana yazdır.
 */

import java.util.Scanner;

public class HWProject6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Başlangıç sayısını giriniz: ");
        int baslangic = input.nextInt();

        System.out.print("Bitiş sayısını giriniz: ");
        int bitis = input.nextInt();

        int enUzunSayi = 0;
        int maksimumAdim = 0;
        long genelZirve = 0;

        for (int sayi = baslangic; sayi <= bitis; sayi++) {
            long gecici = sayi;
            int adim = 0;
            long yerelZirve = gecici;

            while (gecici != 1) {
                if (gecici % 2 == 0) {
                    gecici /= 2;
                } else {
                    gecici = (gecici * 3) + 1;
                }

                if (gecici > yerelZirve) {
                    yerelZirve = gecici;
                }

                adim++;
            }

            if (adim > maksimumAdim) {
                maksimumAdim = adim;
                enUzunSayi = sayi;
                genelZirve = yerelZirve;
            }
        }

        System.out.println("En uzun zinciri üreten sayı: " + enUzunSayi);
        System.out.println("1'e ulaşma adım sayısı: " + maksimumAdim);
        System.out.println("Bu zincirde ulaşılan en yüksek sayı (zirve): " + genelZirve);

        input.close();
    }
}
