package servis;

import alan.akademi.Ders;
import alan.karakter.OgrenciBuyucu;
import alan.karakter.Profesor;
import depo.DersDeposu;

public class NotlandirmaServisi {
    private final DersDeposu dersler;

    public NotlandirmaServisi(DersDeposu dersler) {
        if (dersler == null) throw new IllegalArgumentException("alan.akademi.Ders deposu gerekli.");
        this.dersler = dersler;
    }

    public void notVer(Profesor profesor, String dersKodu, String ogrenciId, double puan) {
        dersler.dersGetir(dersKodu).notVer(profesor, ogrenciId, puan);
    }

    public void notVer(Profesor profesor, String dersKodu, String ogrenciId, String sinavAdi, double puan) {
        dersler.dersGetir(dersKodu).notVer(profesor, ogrenciId, sinavAdi, puan);
    }

    public double ortalamaGetir(String dersKodu, String ogrenciId) {
        return dersler.dersGetir(dersKodu).ortalamaGetir(ogrenciId);
    }

    // Öğrenciler eşit ağırlıktadır. Notu olmayan öğrenci henüz hesaba katılmaz.
    public double sinifOrtalamasi(String dersKodu) {
        Ders ders = dersler.dersGetir(dersKodu);
        double toplam = 0;
        int kisiSayisi = 0;
        for (OgrenciBuyucu ogrenci : ders.getOgrenciler()) {
            if (!ders.sinavlariGetir(ogrenci.getId()).isEmpty()) {
                toplam += ders.ortalamaGetir(ogrenci.getId());
                kisiSayisi++;
            }
        }
        if (kisiSayisi == 0) throw new IllegalStateException("Bu derste henüz not yok.");
        return toplam / kisiSayisi;
    }
}
