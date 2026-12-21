package alan.akademi;

import java.util.ArrayList;
import java.util.List;

public class Turnuva {

    private final String id;
    private final String ad;
    private final List<Duello> duellolar;

    public Turnuva(String id, String ad) {
        this.id = id;
        this.ad = ad;
        this.duellolar = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getAd() {
        return ad;
    }

    public List<Duello> getDuellolar() {
        return new ArrayList<>(duellolar);
    }

    public void duelloEkle(Duello duello) {
        if (duello == null) {
            throw new IllegalArgumentException(
                    "Düello boş olamaz.");
        }

        duellolar.add(duello);
    }

    public boolean tamamlandiMi() {
        if (duellolar.isEmpty()) {
            return false;
        }

        for (Duello duello : duellolar) {
            if (!duello.tamamlandiMi()) {
                return false;
            }
        }

        return true;
    }
}