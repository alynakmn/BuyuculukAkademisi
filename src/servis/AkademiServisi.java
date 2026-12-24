package servis;

import alan.akademi.Ders;
import alan.karakter.OgrenciBuyucu;
import depo.DersDeposu;
import depo.OgrenciDeposu;
import java.util.ArrayList;
import java.util.List;

public class AkademiServisi {
    private final OgrenciDeposu ogrenciler;
    private final DersDeposu dersler;

    public AkademiServisi(OgrenciDeposu ogrenciler, DersDeposu dersler) {
        if (ogrenciler == null || dersler == null) throw new IllegalArgumentException("İki depo da gerekli.");
        this.ogrenciler = ogrenciler;
        this.dersler = dersler;
    }

    private OgrenciBuyucu ogrenciBul(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Öğrenci numarası gerekli.");
        return ogrenciler.idIleBul(id.strip())
                .orElseThrow(() -> new IllegalArgumentException("Öğrenci bulunamadı. " + id));
    }

    public void derseKaydet(String ogrenciId, String dersKodu) {
        OgrenciBuyucu ogrenci = ogrenciBul(ogrenciId);
        Ders ders = dersler.dersGetir(dersKodu);
        ders.kaydet(ogrenci);
    }

    public List<Ders> dersleriGetir(String ogrenciId) {
        OgrenciBuyucu ogrenci = ogrenciBul(ogrenciId);
        List<Ders> sonuc = new ArrayList<>();
        for (Ders ders : dersler.tumunuGetir()) {
            if (ders.kayitliMi(ogrenci.getId())) sonuc.add(ders);
        }
        return List.copyOf(sonuc);
    }
}
