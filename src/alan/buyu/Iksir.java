package alan.buyu;

import alan.karakter.Buyucu;
import java.util.List;

public final class Iksir {
    private final String ad;
    private final List<Malzeme> malzemeler;
    private final int manaMiktari;
    private boolean kullanildi;

    public Iksir(String ad, List<Malzeme> malzemeler) {
        if (ad == null || ad.isBlank() || malzemeler == null || malzemeler.isEmpty()) {
            throw new IllegalArgumentException("İksir adı ve en az bir malzeme gerekli.");
        }
        int toplam = 0;
        for (Malzeme malzeme : malzemeler) {
            if (malzeme == null) throw new IllegalArgumentException("Malzeme boş olamaz.");
            toplam = Math.addExact(toplam, malzeme.getManaDegeri());
        }
        this.ad = ad.strip();
        this.malzemeler = List.copyOf(malzemeler);
        this.manaMiktari = toplam;
    }

    // Üst sınırı ve evcil hayvan bonusunu Buyucu.manaYenile yönetir.
    public int kullan(Buyucu buyucu) {
        if (buyucu == null) throw new IllegalArgumentException("Büyücü gerekli.");
        if (kullanildi) throw new IllegalStateException("Bu iksir zaten kullanıldı.");
        int onceki = buyucu.getMana();
        if (onceki == buyucu.getMaksimumMana()) throw new IllegalStateException("Mana zaten dolu.");
        int eksik = buyucu.getMaksimumMana() - onceki;
        buyucu.manaYenile(Math.min(eksik, manaMiktari));
        kullanildi = true;
        return buyucu.getMana() - onceki;
    }

    public String getAd() { return ad; }
    public List<Malzeme> getMalzemeler() { return malzemeler; }
    public int getManaMiktari() { return manaMiktari; }
    public boolean isKullanildi() { return kullanildi; }
}
