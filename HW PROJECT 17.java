/*
 * HW PROJECT 17
 * 1. Kullanıcıdan pozitif bir tam sayı al.
 * 2. Orijinal sayıyı kaybetmemek için geçici bir değişkene kopyala ve rakamlar toplamını 0 olarak başlat.
 * 3. Geçici sayı 0'dan büyük olduğu sürece 10'a bölümünden kalanı rakamlar toplamına ekle ve geçici sayıyı 10'a böl.
 * 4. Döngü bittiğinde orijinal sayının elde edilen rakamlar toplamına kalansız bölünüp bölünmediğini kontrol et.
 * 5. Kalansız bölünüyorsa Harshad sayısı olduğunu, bölünmüyorsa olmadığını ekrana yazdır.
 */

import java.util.Scanner;

public class HWProject6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Pozitif bir tam sayı giriniz: ");
        int sayi = input.nextInt();

        int gecici = sayi;
        int rakamToplami = 0;

        while (gecici > 0) {
            rakamToplami += gecici % 10;
            gecici /= 10;
        }

        if (sayi > 0 && sayi % rakamToplami == 0) {
            System.out.println(sayi + " bir Harshad sayısıdır. (Rakamlar toplamı: " + rakamToplami + ")");
        } else {
            System.out.println(sayi + " bir Harshad sayısı değildir. (Rakamlar toplamı: " + rakamToplami + ")");
        }

        input.close();
    }
}
