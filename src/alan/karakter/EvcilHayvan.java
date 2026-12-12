package alan.karakter;

public class EvcilHayvan {
    private final String ad;
    private final String tur;
    private final int manaBonusu;

    public EvcilHayvan(String ad, String tur, int manaBonusu) {
        this.ad = ad;
        this.tur = tur;
        this.manaBonusu = Math.max(0, manaBonusu);
    }

    public String getAd() { return ad; }
    public String getTur() { return tur; }
    public int getManaBonusu() { return manaBonusu; }

    @Override
    public String toString() {
        return ad + " [" + tur + ", +" + manaBonusu + " mana]";
    }
}