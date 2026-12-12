package alan.karakter;

import alan.arayuzler.Aranabilir;

public abstract class Buyucu extends Kisi implements Aranabilir {
    private int mana;
    private final int maksimumMana;
    private Hane hane;
    private Asa asa;
    private EvcilHayvan evcilHayvan;

    public Buyucu(String id, String ad, int maksimumMana, Hane hane, Asa asa, EvcilHayvan evcilHayvan) {
        super(id, ad);
        if (maksimumMana <= 0) {
            throw new IllegalArgumentException("Maksimum mana 0'dan büyük olmalıdır.");
        }
        this.maksimumMana = maksimumMana;
        this.mana = maksimumMana;
        this.hane = hane;
        this.asa = asa;
        this.evcilHayvan = evcilHayvan;
    }

    public void manaHarca(int miktar) {
        if (miktar < 0) {
            throw new IllegalArgumentException("Harcanan mana negatif olamaz.");
        }
        if (this.mana < miktar) {
            throw new IllegalStateException(getAd() + " için yetersiz mana! Mevcut mana: " + mana);
        }
        this.mana -= miktar;
    }

    public void manaYenile(int miktar) {
        if (miktar < 0) {
            throw new IllegalArgumentException("Yenilenen mana negatif olamaz.");
        }
        int bonus = (evcilHayvan != null) ? evcilHayvan.getManaBonusu() : 0;
        this.mana = Math.min(maksimumMana, this.mana + miktar + bonus);
    }

    protected int ekipmanGucBonusuGetir() {
        return (asa != null) ? asa.getGucBonusu() : 0;
    }

    public int getMana() { return mana; }
    public int getMaksimumMana() { return maksimumMana; }
    public Hane getHane() { return hane; }
    public Asa getAsa() { return asa; }
    public EvcilHayvan getEvcilHayvan() { return evcilHayvan; }

    @Override
    public boolean eslesiyorMu(String anahtarKelime) {
        if (anahtarKelime == null) return false;
        String aranan = anahtarKelime.toLowerCase();
        return getAd().toLowerCase().contains(aranan) || getId().toLowerCase().contains(aranan);
    }
}