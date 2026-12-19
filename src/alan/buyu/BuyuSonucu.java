package alan.buyu;

import alan.arayuzler.Raporlanabilir;

public final class BuyuSonucu implements Raporlanabilir {
    private final String yapanAdi;
    private final String hedefAdi;
    private final String buyuAdi;
    private final int harcananMana;
    private final int canDegisimi;
    private final int kalkanDegisimi;

    BuyuSonucu(Buyu buyu, BuyucuDurumu yapan, BuyucuDurumu hedef, int eskiCan, int eskiKalkan) {
        yapanAdi = yapan.getBuyucu().getAd();
        hedefAdi = hedef.getBuyucu().getAd();
        buyuAdi = buyu.getAd();
        harcananMana = buyu.getManaBedeli();
        canDegisimi = hedef.getCan() - eskiCan;
        kalkanDegisimi = hedef.getKalkan() - eskiKalkan;
    }

    public String getYapanAdi() { return yapanAdi; }
    public String getHedefAdi() { return hedefAdi; }
    public String getBuyuAdi() { return buyuAdi; }
    public int getHarcananMana() { return harcananMana; }
    public int getCanDegisimi() { return canDegisimi; }
    public int getKalkanDegisimi() { return kalkanDegisimi; }

    @Override
    public String ozetOlustur() {
        return "%s, %s kullandı (-%d mana). %s için can %+d, kalkan %+d."
                .formatted(yapanAdi, buyuAdi, harcananMana, hedefAdi, canDegisimi, kalkanDegisimi);
    }
}
