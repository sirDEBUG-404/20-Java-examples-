/*
 * HW PROJECT 14
 * 1. Kullanıcıdan pozitif bir tam sayı al.
 * 2. En büyük rakam için 0, en küçük rakam için 9 başlangıç değerlerini tanımla.
 * 3. Sayı 0'dan büyük olduğu sürece 10'a bölümünden kalanı alarak her basamağı tek tek kontrol et.
 * 4. Mevcut basamak en büyük rakamdan büyükse en büyük rakamı, en küçük rakamdan küçükse en küçük rakamı güncelle ve sayıyı 10'a böl.
 * 5. Döngü bittiğinde en büyük rakamı, en küçük rakamı ve aralarındaki farkı ekrana yazdır.
 */

import java.util.Scanner;

public class HWProject6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Pozitif bir tam sayı giriniz: ");
        int sayi = input.nextInt();

        int enBuyuk = 0;
        int enKucuk = 9;

        while (sayi > 0) {
            int rakam = sayi % 10;

            if (rakam > enBuyuk) {
                enBuyuk = rakam;
            }

            if (rakam < enKucuk) {
                enKucuk = rakam;
            }

            sayi /= 10;
        }

        int fark = enBuyuk - enKucuk;

        System.out.println("En büyük rakam: " + enBuyuk);
        System.out.println("En küçük rakam: " + enKucuk);
        System.out.println("Aralarındaki fark: " + fark);

        input.close();
    }
}
