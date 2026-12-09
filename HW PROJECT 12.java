/*
 * HW PROJECT 6
 * 1. Kullanıcıdan başlangıç ve bitiş olmak üzere iki pozitif tam sayı al.
 * 2. Dış döngü ile aralıktaki her sayının önce asal olup olmadığını kontrol et.
 * 3. Sayı asalsa, basamaklarını matematiksel bölme/mod işlemiyle ters çevirerek sayının kendisine eşit olup olmadığına (palindrom) bak.
 * 4. Hem asal hem palindrom olan sayıları yazdır, toplam adedini say ve ardışık iki palindrom asal arasındaki en büyük farkı güncelle.
 * 5. Aralık taraması bittiğinde bulunan toplam adedi ve ardışık iki sayı arasındaki maksimum farkı ekrana yazdır.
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
        int oncekiPalindromAsal = -1;
        int enBuyukFark = 0;

        for (int sayi = baslangic; sayi <= bitis; sayi++) {
            if (sayi < 2) {
                continue;
            }

            boolean asalMi = true;
            for (int bolen = 2; bolen * bolen <= sayi; bolen++) {
                if (sayi % bolen == 0) {
                    asalMi = false;
                    break;
                }
            }

            if (asalMi) {
                int gecici = sayi;
                int tersSayi = 0;

                while (gecici > 0) {
                    int sonBasamak = gecici % 10;
                    tersSayi = (tersSayi * 10) + sonBasamak;
                    gecici /= 10;
                }

                if (tersSayi == sayi) {
                    System.out.print(sayi + " ");
                    adet++;

                    if (oncekiPalindromAsal != -1) {
                        int fark = sayi - oncekiPalindromAsal;
                        if (fark > enBuyukFark) {
                            enBuyukFark = fark;
                        }
                    }
                    oncekiPalindromAsal = sayi;
                }
            }
        }

        System.out.println("\nToplam palindromik asal adedi: " + adet);
        System.out.println("Ardışık iki palindrom asal arasındaki en büyük fark: " + enBuyukFark);

        input.close();
    }
}
