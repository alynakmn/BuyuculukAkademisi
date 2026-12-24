package arac;

import java.util.Scanner;

public class GirdiDogrulayici {
    private final Scanner tarayici;

    public GirdiDogrulayici(Scanner tarayici) {
        this.tarayici = tarayici;
    }

    public String metinOku(String mesaj) {
        while (true) {
            System.out.print(mesaj);
            String girdi = tarayici.nextLine().strip();
            if (!girdi.isEmpty()) {
                return girdi;
            }
            System.out.println("Bu alan boş bırakılamaz, tekrar deneyin.");
        }
    }

    public int tamSayiOku(String mesaj, int enAz, int enCok) {
        while (true) {
            System.out.print(mesaj);
            String girdi = tarayici.nextLine().strip();
            try {
                int sayi = Integer.parseInt(girdi);
                if (sayi >= enAz && sayi <= enCok) {
                    return sayi;
                }
                System.out.println("Lütfen " + enAz + " ile " + enCok + " arasında bir sayı girin.");
            } catch (NumberFormatException e) {
                System.out.println("Geçerli bir tam sayı girmelisiniz.");
            }
        }
    }
}