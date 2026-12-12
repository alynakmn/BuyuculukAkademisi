package alan.karakter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OgrenciBuyucu extends Buyucu {
    private int sinifYili;
    private final List<String> ogrenilenBuyuler = new ArrayList<>();

    public OgrenciBuyucu(String id, String ad, int maksimumMana, Hane hane, Asa asa, EvcilHayvan evcilHayvan, int sinifYili) {
        super(id, ad, maksimumMana, hane, asa, evcilHayvan);
        if (sinifYili < 1 || sinifYili > 7) {
            throw new IllegalArgumentException("Sınıf yılı 1 ile 7 arasında olmalıdır.");
        }
        this.sinifYili = sinifYili;
    }

    public void buyuOgren(String buyuAdi) {
        if (buyuAdi != null && !buyuAdi.isBlank() && !ogrenilenBuyuler.contains(buyuAdi)) {
            ogrenilenBuyuler.add(buyuAdi);
        }
    }

    public int getSinifYili() { return sinifYili; }

    public List<String> getOgrenilenBuyuler() {
        return Collections.unmodifiableList(ogrenilenBuyuler);
    }

    @Override
    public String rolBilgisiGetir() {
        return "Öğrenci Büyücü (" + sinifYili + ". Sınıf, +" + ekipmanGucBonusuGetir() + " asa bonusu) - " + getAd();
    }
}