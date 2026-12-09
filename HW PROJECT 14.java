/*
 * HW PROJECT 14
 * 1. Kullanıcıdan pozitif bir tam sayı al.
 * 2. Tek ve çift rakamların toplamları ile adetlerini tutacak 4 ayrı değişkeni 0 olarak başlat.
 * 3. Sayı 0'dan büyük olduğu sürece 10'a bölümünden kalanı alarak son basamağı bul.
 * 4. Basamak çiftse çift toplamına ekleyip çift sayacını artır, tekse tek toplamına ekleyip tek sayacını artır ve sayıyı 10'a böl.
 * 5. Döngü bittiğinde tek ve çift basamakların hem adetlerini hem de toplamlarını ekrana yazdır.
 */

import java.util.Scanner;

public class HWProject6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Pozitif bir tam sayı giriniz: ");
        int sayi = input.nextInt();

        int ciftToplam = 0;
        int tekToplam = 0;
        int ciftAdet = 0;
        int tekAdet = 0;

        while (sayi > 0) {
            int rakam = sayi % 10;

            if (rakam % 2 == 0) {
                ciftToplam += rakam;
                ciftAdet++;
            } else {
                tekToplam += rakam;
                tekAdet++;
            }

            sayi /= 10;
        }

        System.out.println("Çift rakam adedi: " + ciftAdet + " | Toplamı: " + ciftToplam);
        System.out.println("Tek rakam adedi: " + tekAdet + " | Toplamı: " + tekToplam);

        input.close();
    }
}
