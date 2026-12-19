package alan.buyu;

import alan.arayuzler.Raporlanabilir;
import alan.karakter.Buyucu;

// Can ve kalkan karşılaşmaya aittir. Mana büyücüde kalır.
public final class BuyucuDurumu implements Raporlanabilir {
    public static final int MAKSIMUM_CAN = 100;
    public static final int MAKSIMUM_KALKAN = 100;
    private final Buyucu buyucu;
    private int can = MAKSIMUM_CAN;
    private int kalkan;
    private BuyuluEser eser;

    public BuyucuDurumu(Buyucu buyucu) {
        if (buyucu == null) throw new IllegalArgumentException("Büyücü gerekli.");
        this.buyucu = buyucu;
    }

    public void eserKusan(BuyuluEser eser) {
        if (eser == null) throw new IllegalArgumentException("Eser gerekli.");
        this.eser = eser;
    }

    int gucBonusuGetir() {
        int asaBonusu = buyucu.getAsa() == null ? 0 : buyucu.getAsa().getGucBonusu();
        int eserBonusu = eser == null ? 0 : eser.getGucBonusu();
        return Math.addExact(asaBonusu, eserBonusu);
    }

    void hasarAl(int hasar) {
        int emilen = Math.min(kalkan, hasar);
        kalkan -= emilen;
        can = Math.max(0, can - (hasar - emilen));
    }

    void kalkanEkle(int miktar) {
        kalkan += Math.min(miktar, MAKSIMUM_KALKAN - kalkan);
    }

    void iyiles(int miktar) {
        can += Math.min(miktar, MAKSIMUM_CAN - can);
    }

    public Buyucu getBuyucu() { return buyucu; }
    public int getCan() { return can; }
    public int getKalkan() { return kalkan; }

    @Override
    public String ozetOlustur() {
        return buyucu.getAd() + " | Can " + can + " | Kalkan " + kalkan + " | Mana " + buyucu.getMana();
    }
}
