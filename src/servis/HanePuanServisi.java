package servis;

import alan.akademi.HanePuanKaydi;
import alan.karakter.Hane;
import alan.karakter.Profesor;
import java.util.ArrayList;
import java.util.List;

public class HanePuanServisi {
    private final List<HanePuanKaydi> gecmis = new ArrayList<>();

    public HanePuanKaydi puanEkle(Profesor profesor, Hane hane, int miktar, String sebep) {
        return isle(profesor, hane, miktar, sebep, true);
    }

    public HanePuanKaydi puanDus(Profesor profesor, Hane hane, int miktar, String sebep) {
        return isle(profesor, hane, miktar, sebep, false);
    }

    private HanePuanKaydi isle(Profesor profesor, Hane hane, int miktar, String sebep, boolean ekle) {
        if (profesor == null || hane == null || sebep == null || sebep.isBlank() || miktar <= 0) {
            throw new IllegalArgumentException("Profesör, hane, pozitif puan ve sebep gerekli.");
        }
        int onceki = hane.getToplamPuan();
        if (ekle) {
            if (miktar > Integer.MAX_VALUE - onceki) throw new IllegalArgumentException("Puan sınırı aşıldı.");
            profesor.puanVer(hane, miktar);
        } else {
            hane.puanDus(miktar); // Hane, toplamın sıfırın altına inmesini önler.
        }
        // 5 puanlı haneden 10 düşülürse gerçek fark -5 olur.
        HanePuanKaydi kayit = new HanePuanKaydi(profesor, hane, sebep, onceki);
        gecmis.add(kayit);
        return kayit;
    }

    public List<HanePuanKaydi> getGecmis() { return List.copyOf(gecmis); }
}
