package alan.akademi;

import alan.arayuzler.Notlandirilabilir;
import alan.karakter.OgrenciBuyucu;
import java.util.ArrayList;
import java.util.List;

// Her öğrenci ve ders çifti için ayrı bir not listesi tutulur.
// Kayıt nesnesi paket dışına verilmez. Profesör kontrolü alan.akademi.Ders içinde yapılır.
final class DersKaydi implements Notlandirilabilir {
    private final OgrenciBuyucu ogrenci;
    private final List<Sinav> sinavlar = new ArrayList<>();

    DersKaydi(OgrenciBuyucu ogrenci) {
        this.ogrenci = ogrenci;
    }

    @Override
    public void notVer(double puan) {
        int sira = sinavlar.size() + 1;
        while (sinavVarMi("Sınav " + sira)) sira++;
        notVer("Sınav " + sira, puan);
    }

    void notVer(String ad, double puan) {
        Sinav sinav = new Sinav(ad, puan);
        if (sinavVarMi(sinav.getAd())) throw new IllegalStateException("Bu sınavın notu zaten girildi.");
        sinavlar.add(sinav);
    }

    private boolean sinavVarMi(String ad) {
        for (Sinav sinav : sinavlar) {
            if (sinav.getAd().equalsIgnoreCase(ad)) return true;
        }
        return false;
    }

    @Override
    public double ortalamaGetir() {
        if (sinavlar.isEmpty()) throw new IllegalStateException("Henüz sınav notu yok.");
        double toplam = 0;
        for (Sinav sinav : sinavlar) toplam += sinav.getPuan();
        return toplam / sinavlar.size();
    }

    OgrenciBuyucu getOgrenci() { return ogrenci; }
    List<Sinav> getSinavlar() { return List.copyOf(sinavlar); }
}
