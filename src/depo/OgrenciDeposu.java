package depo;

import alan.karakter.OgrenciBuyucu;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class OgrenciDeposu {
    private final List<OgrenciBuyucu> ogrenciler = new ArrayList<>();

    public void kaydet(OgrenciBuyucu ogrenci) {
        if (ogrenci != null) {
            ogrenciler.add(ogrenci);
        }
    }

    public Optional<OgrenciBuyucu> idIleBul(String id) {
        return ogrenciler.stream()
                .filter(o -> o.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    public List<OgrenciBuyucu> tumunuGetir() {
        return Collections.unmodifiableList(ogrenciler);
    }
}