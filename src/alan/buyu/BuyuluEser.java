package alan.buyu;

public final class BuyuluEser {
    private final String ad;
    private final int gucBonusu;

    public BuyuluEser(String ad, int gucBonusu) {
        if (ad == null || ad.isBlank() || gucBonusu <= 0) {
            throw new IllegalArgumentException("Eserin adı ve pozitif güç bonusu olmalı.");
        }
        this.ad = ad.strip();
        this.gucBonusu = gucBonusu;
    }

    public String getAd() { return ad; }
    public int getGucBonusu() { return gucBonusu; }
}
