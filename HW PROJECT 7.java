/*
 * HW PROJECT 6
 * 1. Kullanıcıdan başlangıç ve bitiş olmak üzere iki tam sayı al.
 * 2. Başlangıçtan bitişe kadar her sayıyı dış döngü ile tek tek kontrol et.
 * 3. İç döngü ile o sayının 2'den kendisine kadar olan sayılara bölünüp bölünmediğine bak.
 * 4. Hiçbir sayıya tam bölünmüyorsa asal kabul edip toplama ekle ve asal sayacını artır.
 * 5. Tüm aralık tarandıktan sonra bulunan asal sayı adedini ve toplamını ekrana yazdır.
 */

import java.util.Scanner;

public class HWProject6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Başlangıç sayısını giriniz: ");
        int baslangic = input.nextInt();

        System.out.print("Bitiş sayısını giriniz: ");
        int bitis = input.nextInt();

        int asalToplam = 0;
        int asalAdet = 0;

        for (int sayi = baslangic; sayi <= bitis; sayi++) {
            if (sayi < 2) {
                continue;
            }

            boolean asalMi = true;

            for (int bolen = 2; bolen <= sayi / 2; bolen++) {
                if (sayi % bolen == 0) {
                    asalMi = false;
                    break;
                }
            }

            if (asalMi) {
                System.out.print(sayi + " ");
                asalToplam += sayi;
                asalAdet++;
            }
        }

        System.out.println("\nBulunan asal sayı adedi: " + asalAdet);
        System.out.println("Asal sayıların toplamı: " + asalToplam);

        input.close();
    }
}
