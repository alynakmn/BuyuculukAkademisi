package alan.akademi;

// Bir öğrencinin bir dersteki tek bir sınav sonucu.
public final class Sinav {
    private final String ad;
    private final double puan;

    public Sinav(String ad, double puan) {
        if (ad == null || ad.isBlank()) throw new IllegalArgumentException("Sınav adı gerekli.");
        if (!Double.isFinite(puan) || puan < 0 || puan > 100) {
            throw new IllegalArgumentException("Not 0 ile 100 arasında olmalı.");
        }
        this.ad = ad.strip();
        this.puan = puan;
    }

    public String getAd() { return ad; }
    public double getPuan() { return puan; }
}
