package alan.buyu;

public final class Malzeme {
    private final String ad;
    private final int manaDegeri;

    public Malzeme(String ad, int manaDegeri) {
        if (ad == null || ad.isBlank() || manaDegeri <= 0) {
            throw new IllegalArgumentException("Malzemenin adı ve pozitif mana değeri olmalı.");
        }
        this.ad = ad.strip();
        this.manaDegeri = manaDegeri;
    }

    public String getAd() { return ad; }
    public int getManaDegeri() { return manaDegeri; }
}
