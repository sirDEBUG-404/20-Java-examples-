/*
 * HW PROJECT 6
 * 1. Kullanıcıdan başlangıç ve bitiş olmak üzere iki pozitif tam sayı al.
 * 2. Dış döngü ile aralıktaki her sayının karesini al ve basamak sayısını hesapla.
 * 3. İç döngü ile 10'un kuvvetlerini (10, 100, 1000...) oluşturarak sayının karesini sağ ve sol iki parçaya böl.
 * 4. Sağ parçanın sıfırdan büyük olduğu durumda sağ ve sol parçaların toplamı sayının kendisine eşitse Kaprekar sayısı olarak yazdır.
 * 5. Tüm aralık bittiğinde bulunan toplam Kaprekar sayısı adedini ekrana yazdır.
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
            long kare = (long) sayi * sayi;
            long gecici = kare;
            int basamakSayisi = 0;

            while (gecici > 0) {
                basamakSayisi++;
                gecici /= 10;
            }

            long bolen = 1;
            boolean kaprekarMi = false;

            for (int i = 1; i <= basamakSayisi; i++) {
                bolen *= 10;

                if (bolen == sayi) {
                    continue;
                }

                long sagParca = kare % bolen;
                long solParca = kare / bolen;

                if (sagParca > 0 && (solParca + sagParca == sayi)) {
                    kaprekarMi = true;
                    break;
                }
            }

            if (kaprekarMi) {
                System.out.print(sayi + " ");
                adet++;
            }
        }

        System.out.println("\nToplam Kaprekar sayısı adedi: " + adet);
        input.close();
    }
}
