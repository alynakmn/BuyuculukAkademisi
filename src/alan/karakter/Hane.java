package alan.karakter;

import alan.arayuzler.Aranabilir;
import alan.arayuzler.Raporlanabilir;

public class Hane implements Aranabilir, Raporlanabilir {
    private final String ad;
    private int toplamPuan;

    public Hane(String ad) {
        if (ad == null || ad.isBlank()) {
            throw new IllegalArgumentException("Hane adı boş olamaz.");
        }
        this.ad = ad;
        this.toplamPuan = 0;
    }

    public void puanEkle(int puan) {
        if (puan <= 0) {
            throw new IllegalArgumentException("Eklenecek puan pozitif olmalıdır.");
        }
        this.toplamPuan += puan;
    }

    public void puanDus(int puan) {
        if (puan <= 0) {
            throw new IllegalArgumentException("Düşülecek puan pozitif olmalıdır.");
        }
        this.toplamPuan = Math.max(0, this.toplamPuan - puan);
    }

    public String getAd() { return ad; }
    public int getToplamPuan() { return toplamPuan; }

    @Override
    public boolean eslesiyorMu(String anahtarKelime) {
        return anahtarKelime != null && ad.toLowerCase().contains(anahtarKelime.toLowerCase());
    }

    @Override
    public String ozetOlustur() {
        return "Hane: " + ad + " | Toplam Puan: " + toplamPuan;
    }
}