package alan.buyu;

import alan.arayuzler.Aranabilir;
import alan.arayuzler.Buyulenebilir;
import alan.karakter.Buyucu;
import alan.karakter.OgrenciBuyucu;
import alan.karakter.Profesor;
import java.util.Locale;

public abstract class Buyu implements Buyulenebilir, Aranabilir {
    private final String ad;
    private final String element;
    private final int manaBedeli;
    private final int temelGuc;
    private final boolean sadeceProfesor;

    protected Buyu(String ad, String element, int manaBedeli, int temelGuc, boolean sadeceProfesor) {
        if (ad == null || ad.isBlank() || element == null || element.isBlank()) {
            throw new IllegalArgumentException("Büyü adı ve elementi gerekli.");
        }
        if (manaBedeli <= 0 || temelGuc <= 0) {
            throw new IllegalArgumentException("Mana bedeli ve güç pozitif olmalı.");
        }
        this.ad = ad.strip();
        this.element = element.strip();
        this.manaBedeli = manaBedeli;
        this.temelGuc = temelGuc;
        this.sadeceProfesor = sadeceProfesor;
    }

    @Override
    public boolean buyuYapabilirMi(int mevcutMana) {
        return mevcutMana >= manaBedeli;
    }

    @Override
    public boolean eslesiyorMu(String anahtarKelime) {
        if (anahtarKelime == null || anahtarKelime.isBlank()) return false;
        Locale tr = Locale.forLanguageTag("tr");
        return ad.toLowerCase(tr).contains(anahtarKelime.strip().toLowerCase(tr));
    }

    public boolean ogrenildiMi(OgrenciBuyucu ogrenci) {
        for (String buyuAdi : ogrenci.getOgrenilenBuyuler()) {
            if (ad.equalsIgnoreCase(buyuAdi.strip())) return true;
        }
        return false;
    }

    public final BuyuSonucu uygula(BuyucuDurumu yapan, BuyucuDurumu hedef) {
        if (yapan == null || hedef == null) throw new IllegalArgumentException("Yapan ve hedef gerekli.");
        Buyucu buyucu = yapan.getBuyucu();
        if (yapan.getCan() == 0 || hedef.getCan() == 0) {
            throw new IllegalStateException("Canı sıfır olan büyücü bu tura katılamaz.");
        }
        if (sadeceProfesor && !(buyucu instanceof Profesor)) {
            throw new IllegalStateException("Bu büyüyü yalnızca profesör kullanabilir.");
        }
        if (buyucu instanceof OgrenciBuyucu ogrenci && !ogrenildiMi(ogrenci)) {
            throw new IllegalStateException(buyucu.getAd() + " henüz " + ad + " büyüsünü öğrenmedi.");
        }
        if (!buyuYapabilirMi(buyucu.getMana())) {
            throw new IllegalStateException("Yetersiz mana. Gereken " + manaBedeli + ", kalan " + buyucu.getMana());
        }

        int guc = Math.addExact(temelGuc, yapan.gucBonusuGetir());
        int eskiCan = hedef.getCan();
        int eskiKalkan = hedef.getKalkan();
        buyucu.manaHarca(manaBedeli);
        etkiUygula(hedef, guc);
        return new BuyuSonucu(this, yapan, hedef, eskiCan, eskiKalkan);
    }

    protected abstract void etkiUygula(BuyucuDurumu hedef, int guc);

    public String getAd() { return ad; }
    public String getElement() { return element; }
    public int getManaBedeli() { return manaBedeli; }
    public int getTemelGuc() { return temelGuc; }
    public boolean isSadeceProfesor() { return sadeceProfesor; }
}
