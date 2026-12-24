package depo;

import alan.akademi.Duello;
import java.util.ArrayList;
import java.util.List;

public class DuelloDeposu {

    private final List<Duello> duellolar =
            new ArrayList<>();

    public void ekle(Duello duello) {
        if (duello == null) {
            throw new IllegalArgumentException(
                    "Düello boş olamaz.");
        }

        if (bul(duello.getId()) != null) {
            throw new IllegalArgumentException(
                    "Bu düello zaten kayıtlı.");
        }

        duellolar.add(duello);
    }

    public Duello bul(String id) {
        for (Duello duello : duellolar) {
            if (duello.getId().equals(id)) {
                return duello;
            }
        }
        return null;
    }

    public List<Duello> tumunuGetir() {
        return new ArrayList<>(duellolar);
    }

    public void sil(String id) {
        duellolar.removeIf(
                duello -> duello.getId().equals(id));
    }
}
