import alan.karakter.*;
import depo.OgrenciDeposu;

public class Main {
    public static void main(String[] args) {
        Hane atesHanesi = new Hane("Ateş Hanesi");
        Asa asa = new Asa("Meşe", "Anka Tüyü", 15);
        EvcilHayvan baykus = new EvcilHayvan("Buz", "Kar Baykuşu", 10);

        OgrenciBuyucu ogrenci = new OgrenciBuyucu("OGR-01", "Arda", 100, atesHanesi, asa, baykus, 2);
        Profesor profesor = new Profesor("PRF-01", "Selin Hoca", 250, atesHanesi, asa, null, "İksir");

        OgrenciDeposu depo = new OgrenciDeposu();
        depo.kaydet(ogrenci);

        profesor.puanVer(atesHanesi, 20, "Başarılı iksir deneyi");
        ogrenci.manaHarca(30);

        System.out.println(ogrenci.rolBilgisiGetir());
        System.out.println("Kalan Mana: " + ogrenci.getMana());
        System.out.println(atesHanesi.ozetOlustur());
    }
}