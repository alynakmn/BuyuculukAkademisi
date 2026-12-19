package depo;

import alan.buyu.Buyu;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BuyuDeposu {
    private final List<Buyu> buyuler = new ArrayList<>();

    public void kaydet(Buyu buyu) {
        if (buyu == null) throw new IllegalArgumentException("Büyü gerekli.");
        if (adIleBul(buyu.getAd()).isPresent()) throw new IllegalArgumentException("Bu büyü zaten kayıtlı.");
        buyuler.add(buyu);
    }

    public Optional<Buyu> adIleBul(String ad) {
        if (ad == null) return Optional.empty();
        for (Buyu buyu : buyuler) {
            if (buyu.getAd().equalsIgnoreCase(ad.strip())) return Optional.of(buyu);
        }
        return Optional.empty();
    }

    public List<Buyu> ara(String adParcasi) {
        List<Buyu> sonuc = new ArrayList<>();
        for (Buyu buyu : buyuler) {
            if (buyu.eslesiyorMu(adParcasi)) sonuc.add(buyu);
        }
        return List.copyOf(sonuc);
    }

    public List<Buyu> ara(String element, int enFazlaMana) {
        if (element == null || element.isBlank() || enFazlaMana < 0) {
            throw new IllegalArgumentException("Element ve sıfırdan küçük olmayan mana sınırı gerekli.");
        }
        List<Buyu> sonuc = new ArrayList<>();
        for (Buyu buyu : buyuler) {
            if (buyu.getElement().equalsIgnoreCase(element.strip()) && buyu.buyuYapabilirMi(enFazlaMana)) {
                sonuc.add(buyu);
            }
        }
        return List.copyOf(sonuc);
    }

    public List<Buyu> tumunuGetir() { return List.copyOf(buyuler); }
}
