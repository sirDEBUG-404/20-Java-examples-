
/*
 * HW PROJECT 6
 * 1. Kullanıcıdan pozitif bir tam sayı al.
 * 2. Toplam ve basamak sayacı değişkenlerini 0 olarak başlat.
 * 3. Sayı 0'dan büyük olduğu sürece 10'a bölümünden kalanı toplama ekle, sayacı artır ve sayıyı 10'a böl.
 * 4. Döngü bitince basamak sayısını ve rakamlar toplamını ekrana yazdır.
 */

import java.util.Scanner;

public class HWProject6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Pozitif bir tam sayı giriniz: ");
        int sayi = input.nextInt();

        int toplam = 0;
        int basamakSayisi = 0;

        while (sayi > 0) {
            int sonBasamak = sayi % 10;
            toplam = toplam + sonBasamak;
            basamakSayisi++;
            sayi = sayi / 10;
        }

        System.out.println("Basamak sayısı: " + basamakSayisi);
        System.out.println("Rakamlar toplamı: " + toplam);

        input.close();
    }
}
