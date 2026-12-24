package servis;

import alan.akademi.Duello;
import alan.karakter.Buyucu;
import depo.DuelloDeposu;
import istisna.AkademiIstisnasi;
import java.util.List;

public class DuelloServisi {

    private final DuelloDeposu duelloDeposu;

    public DuelloServisi(DuelloDeposu duelloDeposu) {
        this.duelloDeposu = duelloDeposu;
    }

    public Duello duelloBaslat(String id,
                               Buyucu birinciBuyucu,
                               Buyucu ikinciBuyucu) {

        if (birinciBuyucu == null || ikinciBuyucu == null) {
            throw new AkademiIstisnasi(
                    "Büyücüler boş olamaz.");
        }

        if (birinciBuyucu.getId().equals(ikinciBuyucu.getId())) {
            throw new AkademiIstisnasi(
                    "Büyücü kendisiyle düello yapamaz.");
        }

        if (id == null || id.isBlank()) {
            throw new AkademiIstisnasi(
                    "Düello kimliği boş olamaz.");
        }

        Duello duello = new Duello(
                id, birinciBuyucu, ikinciBuyucu);

        duelloDeposu.ekle(duello);

        return duello;
    }

    public Duello duelloBul(String id) {
        Duello duello = duelloDeposu.bul(id);

        if (duello == null) {
            throw new AkademiIstisnasi(
                    "Düello bulunamadı.");
        }

        return duello;
    }

    public void duelloyuBitir(String id, Buyucu kazanan) {
        Duello duello = duelloBul(id);
        duello.duelloyuBitir(kazanan);
    }

    public List<Duello> duellolariListele() {
        return duelloDeposu.tumunuGetir();
    }
}