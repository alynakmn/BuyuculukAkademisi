package uygulama;

import alan.karakter.*;
        import arac.CsvVeriYukleyici;
import arac.GirdiDogrulayici;
import arac.IdUretici;
import depo.BuyuDeposu;
import depo.DuelloDeposu;
import depo.OgrenciDeposu;
import depo.ProfesorDeposu;
import servis.BuyuYapmaServisi;
import servis.DuelloServisi;
import servis.RaporServisi;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class AkademiUygulamasi {
    public static void main(String[] args) {
        Map<String, Hane> haneler = new LinkedHashMap<>();
        haneler.put("Ateş Hanesi", new Hane("Ateş Hanesi"));
        haneler.put("Su Hanesi", new Hane("Su Hanesi"));
        haneler.put("Hava Hanesi", new Hane("Hava Hanesi"));
        haneler.put("Toprak Hanesi", new Hane("Toprak Hanesi"));

        OgrenciDeposu ogrenciDeposu = new OgrenciDeposu();
        ProfesorDeposu profesorDeposu = new ProfesorDeposu();
        BuyuDeposu buyuDeposu = new BuyuDeposu();
        DuelloDeposu duelloDeposu = new DuelloDeposu();

        profesorDeposu.kaydet(new Profesor(
                "PRF-01", "Selin Hoca", 250,
                haneler.get("Ateş Hanesi"),
                new Asa("Ceviz", "Ejderha Teli", 10),
                null, "İksir"
        ));

        CsvVeriYukleyici yukleyici = new CsvVeriYukleyici();
        yukleyici.ogrencileriYukle("ogrenciler.csv", ogrenciDeposu, haneler);
        yukleyici.buyuleriYukle("buyuler.csv", buyuDeposu);

        BuyuYapmaServisi buyuServisi = new BuyuYapmaServisi(buyuDeposu);
        DuelloServisi duelloServisi = new DuelloServisi(duelloDeposu);
        RaporServisi raporServisi = new RaporServisi(
                new ArrayList<>(haneler.values()), buyuServisi, duelloServisi
        );

        try (Scanner tarayici = new Scanner(System.in)) {
            KonsolMenusu menu = new KonsolMenusu(
                    ogrenciDeposu, profesorDeposu, buyuDeposu,
                    haneler, buyuServisi, duelloServisi,
                    raporServisi, new GirdiDogrulayici(tarayici), new IdUretici()
            );
            menu.baslat();
        }
    }
}