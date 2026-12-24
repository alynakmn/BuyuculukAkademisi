package depo;

import alan.akademi.Ders;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DersDeposu {
    private final List<Ders> dersler = new ArrayList<>();

    public void kaydet(Ders ders) {
        if (ders == null) throw new IllegalArgumentException("alan.akademi.Ders gerekli.");
        if (kodIleBul(ders.getKod()).isPresent()) throw new IllegalArgumentException("Bu ders kodu kayıtlı.");
        dersler.add(ders);
    }

    public Optional<Ders> kodIleBul(String kod) {
        if (kod == null) return Optional.empty();
        for (Ders ders : dersler) {
            if (ders.getKod().equalsIgnoreCase(kod.strip())) return Optional.of(ders);
        }
        return Optional.empty();
    }

    public Ders dersGetir(String kod) {
        return kodIleBul(kod).orElseThrow(() -> new IllegalArgumentException("alan.akademi.Ders bulunamadı. " + kod));
    }

    public List<Ders> ara(String kelime) { return ara(kelime, 0); }

    public List<Ders> ara(String kelime, int enAzBosYer) {
        if (enAzBosYer < 0) throw new IllegalArgumentException("Boş yer sayısı negatif olamaz.");
        List<Ders> sonuc = new ArrayList<>();
        for (Ders ders : dersler) {
            if (ders.eslesiyorMu(kelime) && ders.bosKontenjan() >= enAzBosYer) sonuc.add(ders);
        }
        return List.copyOf(sonuc);
    }

    public List<Ders> tumunuGetir() { return List.copyOf(dersler); }
}
