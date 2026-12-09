/*
 * HW PROJECT 13
 * 1. Kullanıcıdan iki pozitif tam sayı al.
 * 2. İki sayıdan küçük olanı belirleyerek döngü sınırını oluştur.
 * 3. 1'den küçük sayıya kadar olan tüm tam sayıları döngü ile kontrol et ve her iki sayıyı da tam bölen en büyük sayıyı (EBOB) kaydet.
 * 4. Bulunan EBOB değerini kullanarak EKOK = (sayi1 * sayi2) / EBOB formülüyle EKOK değerini hesapla.
 * 5. Hesaplanan EBOB ve EKOK değerlerini ekrana yazdır.
 */

import java.util.Scanner;

public class HWProject6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Birinci sayıyı giriniz: ");
        int sayi1 = input.nextInt();

        System.out.print("İkinci sayıyı giriniz: ");
        int sayi2 = input.nextInt();

        int kucukSayi = (sayi1 < sayi2) ? sayi1 : sayi2;
        int ebob = 1;

        for (int i = 1; i <= kucukSayi; i++) {
            if (sayi1 % i == 0 && sayi2 % i == 0) {
                ebob = i;
            }
        }

        int ekok = (sayi1 * sayi2) / ebob;

        System.out.println("EBOB: " + ebob);
        System.out.println("EKOK: " + ekok);

        input.close();
    }
}
