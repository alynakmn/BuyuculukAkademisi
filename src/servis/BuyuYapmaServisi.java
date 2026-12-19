package servis;

import alan.buyu.Buyu;
import alan.buyu.BuyuSonucu;
import alan.buyu.BuyucuDurumu;
import alan.karakter.OgrenciBuyucu;
import depo.BuyuDeposu;
import java.util.HashMap;
import java.util.Map;

public class BuyuYapmaServisi {
    private final BuyuDeposu depo;
    private final Map<String, Integer> kullanimSayilari = new HashMap<>();

    public BuyuYapmaServisi(BuyuDeposu depo) {
        if (depo == null) throw new IllegalArgumentException("Büyü deposu gerekli.");
        this.depo = depo;
    }

    private Buyu bul(String ad) {
        return depo.adIleBul(ad).orElseThrow(() -> new IllegalArgumentException("Büyü bulunamadı. " + ad));
    }

    public void buyuOgret(OgrenciBuyucu ogrenci, String ad) {
        if (ogrenci == null) throw new IllegalArgumentException("Öğrenci gerekli.");
        Buyu buyu = bul(ad);
        if (buyu.isSadeceProfesor()) throw new IllegalStateException("Bu büyü öğrenciye öğretilemez.");
        if (!buyu.ogrenildiMi(ogrenci)) {
            ogrenci.buyuOgren(buyu.getAd());
        }
    }

    public BuyuSonucu buyuYap(BuyucuDurumu yapan, String ad) {
        return buyuYap(yapan, yapan, ad);
    }

    public BuyuSonucu buyuYap(BuyucuDurumu yapan, BuyucuDurumu hedef, String ad) {
        Buyu buyu = bul(ad);
        BuyuSonucu sonuc = buyu.uygula(yapan, hedef);
        int sayi = kullanimSayilari.getOrDefault(buyu.getAd(), 0);
        kullanimSayilari.put(buyu.getAd(), sayi + 1);
        return sonuc;
    }

    public Map<String, Integer> getKullanimSayilari() { return Map.copyOf(kullanimSayilari); }
}
