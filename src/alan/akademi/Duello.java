package alan.akademi;

import alan.karakter.Buyucu;

public class Duello {

    private final String id;
    private final Buyucu birinciBuyucu;
    private final Buyucu ikinciBuyucu;
    private Buyucu kazanan;
    private boolean tamamlandi;

    public Duello(String id, Buyucu birinciBuyucu,
                  Buyucu ikinciBuyucu) {

        this.id = id;
        this.birinciBuyucu = birinciBuyucu;
        this.ikinciBuyucu = ikinciBuyucu;
        this.kazanan = null;
        this.tamamlandi = false;
    }

    public String getId() {
        return id;
    }

    public Buyucu getBirinciBuyucu() {
        return birinciBuyucu;
    }

    public Buyucu getIkinciBuyucu() {
        return ikinciBuyucu;
    }

    public Buyucu getKazanan() {
        return kazanan;
    }

    public boolean tamamlandiMi() {
        return tamamlandi;
    }

    public void duelloyuBitir(Buyucu kazanan) {
        if (tamamlandi) {
            throw new IllegalStateException(
                    "Düello zaten tamamlandı.");
        }

        if (kazanan == null ||
                (kazanan != birinciBuyucu &&
                        kazanan != ikinciBuyucu)) {
            throw new IllegalArgumentException(
                    "Geçersiz kazanan.");
        }

        this.kazanan = kazanan;
        this.tamamlandi = true;
    }
}
