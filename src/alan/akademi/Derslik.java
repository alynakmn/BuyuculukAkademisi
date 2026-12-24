package alan.akademi;

public final class Derslik {
    private final String ad;
    private final int kapasite;

    public Derslik(String ad, int kapasite) {
        if (ad == null || ad.isBlank() || kapasite <= 0) {
            throw new IllegalArgumentException("Dersliğin adı ve pozitif kapasitesi olmalı.");
        }
        this.ad = ad.strip();
        this.kapasite = kapasite;
    }

    public String getAd() { return ad; }
    public int getKapasite() { return kapasite; }
}
