/*
 * HW PROJECT 6
 * 1. Kullanıcıdan başlangıç ve bitiş olmak üzere iki pozitif tam sayı al.
 * 2. Dış döngü ile aralıktaki her sayının kendisi hariç pozitif tam bölenlerinin toplamını (esSayi) hesapla.
 * 3. Bulunan esSayi aralık içindeyse ve ilk sayıdan büyükse, bu sayının da kendi bölenleri toplamını (kontrolToplam) hesapla.
 * 4. İkinci toplam ilk sayıya eşitse bu iki sayıyı arkadaş sayı çifti olarak ekrana yazdır ve çift sayacını artır.
 * 5. Tüm aralık bittiğinde bulunan toplam arkadaş sayı çifti adedini ekrana yazdır.
 */

import java.util.Scanner;

public class HWProject6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Başlangıç sayısını giriniz: ");
        int baslangic = input.nextInt();

        System.out.print("Bitiş sayısını giriniz: ");
        int bitis = input.nextInt();

        int ciftAdet = 0;

        for (int sayi = baslangic; sayi <= bitis; sayi++) {
            int esSayi = 0;

            for (int i = 1; i <= sayi / 2; i++) {
                if (sayi % i == 0) {
                    esSayi += i;
                }
            }

            if (esSayi > sayi && esSayi <= bitis) {
                int kontrolToplam = 0;

                for (int j = 1; j <= esSayi / 2; j++) {
                    if (esSayi % j == 0) {
                        kontrolToplam += j;
                    }
                }

                if (kontrolToplam == sayi) {
                    System.out.println("(" + sayi + " - " + esSayi + ")");
                    ciftAdet++;
                }
            }
        }

        System.out.println("Bulunan arkadaş sayı çifti adedi: " + ciftAdet);
        input.close();
    }
}
