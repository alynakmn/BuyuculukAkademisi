package alan.karakter;

public abstract class Kisi {
    private final String id;
    private String ad;

    public Kisi(String id, String ad) {
        if (id == null || id.isBlank() || ad == null || ad.isBlank()) {
            throw new IllegalArgumentException("Kimlik (ID) ve ad boş bırakılamaz.");
        }
        this.id = id;
        this.ad = ad;
    }

    public String getId() { return id; }
    public String getAd() { return ad; }

    public void setAd(String ad) {
        if (ad != null && !ad.isBlank()) {
            this.ad = ad;
        }
    }

    public abstract String rolBilgisiGetir();
}