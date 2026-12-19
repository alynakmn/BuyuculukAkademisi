package test;

import alan.buyu.*;
import alan.karakter.*;
import depo.BuyuDeposu;
import servis.BuyuYapmaServisi;
import java.util.List;

public class BuyuTesti {
    public static void main(String[] args) {
        Hane hane = new Hane("Ateş");
        Asa asa = new Asa("Meşe", "Kehribar", 5);
        OgrenciBuyucu ogrenci = new OgrenciBuyucu("O1", "Öğrenci", 100, hane, asa, null, 2);
        Profesor profesor = new Profesor("P1", "Profesör", 150, hane, null, null, "Büyü");

        BuyuDeposu depo = new BuyuDeposu();
        depo.kaydet(new SaldiriBuyusu("Kor", "Ateş", 20, 45));
        depo.kaydet(new SavunmaBuyusu("Buz Kalkanı", "Su", 10, 10));
        depo.kaydet(new IyilestirmeBuyusu("Şifa", "Su", 15, 15));
        BuyuYapmaServisi servis = new BuyuYapmaServisi(depo);

        BuyucuDurumu cirak = new BuyucuDurumu(ogrenci);
        BuyucuDurumu hoca = new BuyucuDurumu(profesor);
        cirak.eserKusan(new BuyuluEser("Ay Taşı", 5));

        try {
            servis.buyuYap(cirak, hoca, "Kor");
            throw new AssertionError("Öğrenilmemiş büyü kullanıldı.");
        } catch (IllegalStateException e) {
            System.out.println("Öğrenme kontrolü geçti. " + e.getMessage());
        }

        for (Buyu buyu : depo.tumunuGetir()) {
            servis.buyuOgret(ogrenci, buyu.getAd());
        }

        System.out.println(servis.buyuYap(cirak, "Buz Kalkanı").ozetOlustur());
        System.out.println(servis.buyuYap(hoca, cirak, "Kor").ozetOlustur());
        if (cirak.getKalkan() != 0 || cirak.getCan() != 75) {
            throw new AssertionError("Kalkan hasarı yanlış karşıladı.");
        }

        System.out.println(servis.buyuYap(cirak, "Şifa").ozetOlustur());
        System.out.println(servis.buyuYap(cirak, hoca, "Kor").ozetOlustur());

        Iksir iksir = new Iksir("Çiy İksiri", List.of(new Malzeme("Nane", 5), new Malzeme("Çiy", 10)));
        System.out.println("İksirden kazanılan mana: " + iksir.kullan(ogrenci));
        System.out.println(cirak.ozetOlustur());
        System.out.println(hoca.ozetOlustur());

        if (cirak.getCan() != 100 || hoca.getCan() != 45 || ogrenci.getMana() != 70) {
            throw new AssertionError("Büyü veya iksir etkisi yanlış hesaplandı.");
        }
        System.out.println("Büyü testi başarılı.");
    }
}
