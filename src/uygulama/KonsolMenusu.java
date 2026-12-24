package uygulama;

import alan.akademi.Duello;
import alan.buyu.Buyu;
import alan.buyu.BuyuSonucu;
import alan.buyu.BuyucuDurumu;
import alan.karakter.*;
        import arac.GirdiDogrulayici;
import arac.IdUretici;
import depo.BuyuDeposu;
import depo.OgrenciDeposu;
import depo.ProfesorDeposu;
import istisna.AkademiIstisnasi;
import servis.BuyuYapmaServisi;
import servis.DuelloServisi;
import servis.RaporServisi;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class KonsolMenusu {
    private final OgrenciDeposu ogrenciDeposu;
    private final ProfesorDeposu profesorDeposu;
    private final BuyuDeposu buyuDeposu;
    private final Map<String, Hane> haneler;
    private final BuyuYapmaServisi buyuServisi;
    private final DuelloServisi duelloServisi;
    private final RaporServisi raporServisi;
    private final GirdiDogrulayici dogrulayici;
    private final IdUretici idUretici;

    public KonsolMenusu(OgrenciDeposu ogrenciDeposu, ProfesorDeposu profesorDeposu, BuyuDeposu buyuDeposu,
                        Map<String, Hane> haneler, BuyuYapmaServisi buyuServisi, DuelloServisi duelloServisi,
                        RaporServisi raporServisi, GirdiDogrulayici dogrulayici, IdUretici idUretici) {
        this.ogrenciDeposu = ogrenciDeposu;
        this.profesorDeposu = profesorDeposu;
        this.buyuDeposu = buyuDeposu;
        this.haneler = haneler;
        this.buyuServisi = buyuServisi;
        this.duelloServisi = duelloServisi;
        this.raporServisi = raporServisi;
        this.dogrulayici = dogrulayici;
        this.idUretici = idUretici;
    }

    public void baslat() {
        boolean devam = true;
        while (devam) {
            System.out.println("\n--- BÜYÜCÜLÜK AKADEMİSİ MENÜSÜ ---");
            System.out.println("1. Öğrencileri Listele");
            System.out.println("2. Yeni Öğrenci Kaydet");
            System.out.println("3. Öğrenciye Büyü Öğret");
            System.out.println("4. Büyü Yap");
            System.out.println("5. Hane Puanı Ver");
            System.out.println("6. Düello Yap");
            System.out.println("7. Raporu Göster ve Dosyaya Yaz");
            System.out.println("0. Çıkış");

            int secim = dogrulayici.tamSayiOku("Seçiminiz: ", 0, 7);
            try {
                switch (secim) {
                    case 1 -> ogrencileriListele();
                    case 2 -> yeniOgrenciKaydet();
                    case 3 -> buyuOgret();
                    case 4 -> buyuYap();
                    case 5 -> hanePuaniVer();
                    case 6 -> duelloYap();
                    case 7 -> {
                        System.out.println("\n" + raporServisi.ozetOlustur());
                        raporServisi.dosyayaYaz("akademi_raporu.txt");
                    }
                    case 0 -> {
                        devam = false;
                        System.out.println("Programdan çıkılıyor.");
                    }
                }
            } catch (AkademiIstisnasi | IllegalArgumentException | IllegalStateException e) {
                System.out.println("İşlem gerçekleştirilemedi: " + e.getMessage());
            }
        }
    }

    private void ogrencileriListele() {
        List<OgrenciBuyucu> liste = ogrenciDeposu.tumunuGetir();
        if (liste.isEmpty()) {
            System.out.println("Kayıtlı öğrenci yok.");
            return;
        }
        for (OgrenciBuyucu o : liste) {
            System.out.println(o.getId() + " | " + o.rolBilgisiGetir() +
                    " | " + o.getHane().getAd() + " | Mana: " + o.getMana() +
                    " | Büyüler: " + o.getOgrenilenBuyuler());
        }
    }

    private void yeniOgrenciKaydet() {
        String ad = dogrulayici.metinOku("Öğrenci adı: ");
        int mana = dogrulayici.tamSayiOku("Maksimum mana (1-500): ", 1, 500);
        int sinifYili = dogrulayici.tamSayiOku("Sınıf yılı (1-7): ", 1, 7);
        Hane hane = haneSec();
        String id = idUretici.yeniOgrenciId();
        while (ogrenciDeposu.idIleBul(id).isPresent()) {
            id = idUretici.yeniOgrenciId();
        }
        Asa asa = new Asa("Meşe", "Anka Tüyü", 5);
        ogrenciDeposu.kaydet(new OgrenciBuyucu(id, ad, mana, hane, asa, null, sinifYili));
        System.out.println("Kaydedildi! Öğrenci ID: " + id);
    }

    private void buyuOgret() {
        OgrenciBuyucu ogrenci = ogrenciSec("Öğrenci ID: ");
        Buyu buyu = buyuSec();
        buyuServisi.buyuOgret(ogrenci, buyu.getAd());
        System.out.println(ogrenci.getAd() + ", " + buyu.getAd() + " büyüsünü öğrendi.");
    }

    private void buyuYap() {
        OgrenciBuyucu yapan = ogrenciSec("Büyüyü yapan öğrenci ID: ");
        OgrenciBuyucu hedef = ogrenciSec("Hedef öğrenci ID (kendisi için aynı ID): ");
        Buyu buyu = buyuSec();
        BuyucuDurumu yapanDurum = new BuyucuDurumu(yapan);
        BuyuSonucu sonuc = yapan.getId().equalsIgnoreCase(hedef.getId())
                ? buyuServisi.buyuYap(yapanDurum, buyu.getAd())
                : buyuServisi.buyuYap(yapanDurum, new BuyucuDurumu(hedef), buyu.getAd());
        System.out.println(sonuc.ozetOlustur());
    }

    private void hanePuaniVer() {
        List<Profesor> profesorler = profesorDeposu.tumunuGetir();
        if (profesorler.isEmpty()) {
            System.out.println("Kayıtlı profesör bulunamadı.");
            return;
        }
        Hane hane = haneSec();
        int puan = dogrulayici.tamSayiOku("Eklenecek puan (1-100): ", 1, 100);
        String sebep = dogrulayici.metinOku("Sebep: ");
        profesorler.get(0).puanVer(hane, puan, sebep);
    }

    private void duelloYap() {
        OgrenciBuyucu birinci = ogrenciSec("1. Büyücü ID: ");
        OgrenciBuyucu ikinci = ogrenciSec("2. Büyücü ID: ");
        Duello duello = duelloServisi.duelloBaslat(idUretici.yeniDuelloId(), birinci, ikinci);

        System.out.println("Kazananı seçin: 1) " + birinci.getAd() + "   2) " + ikinci.getAd());
        int kazananSecim = dogrulayici.tamSayiOku("Kazanan (1 veya 2): ", 1, 2);
        Buyucu kazanan = (kazananSecim == 1) ? birinci : ikinci;

        duelloServisi.duelloyuBitir(duello.getId(), kazanan);
        if (kazanan.getHane() != null) {
            kazanan.getHane().puanEkle(10);
        }
        System.out.println(duello.getId() + " tamamlandı! Kazanan: " + kazanan.getAd() + " (+10 hane puanı)");
    }

    private OgrenciBuyucu ogrenciSec(String mesaj) {
        if (ogrenciDeposu.tumunuGetir().isEmpty()) {
            throw new IllegalStateException("Önce öğrenci eklemelisiniz.");
        }
        ogrencileriListele();
        String id = dogrulayici.metinOku(mesaj);
        return ogrenciDeposu.idIleBul(id)
                .orElseThrow(() -> new IllegalArgumentException("Öğrenci bulunamadı: " + id));
    }

    private Hane haneSec() {
        List<Hane> liste = new ArrayList<>(haneler.values());
        for (int i = 0; i < liste.size(); i++) {
            System.out.println((i + 1) + ". " + liste.get(i).getAd());
        }
        int secim = dogrulayici.tamSayiOku("Hane seçin: ", 1, liste.size());
        return liste.get(secim - 1);
    }

    private Buyu buyuSec() {
        List<Buyu> liste = buyuDeposu.tumunuGetir();
        if (liste.isEmpty()) {
            throw new IllegalStateException("Kayıtlı büyü bulunamadı.");
        }
        for (int i = 0; i < liste.size(); i++) {
            Buyu b = liste.get(i);
            System.out.println((i + 1) + ". " + b.getAd() + " (" + b.getElement() + ", mana: " + b.getManaBedeli() + ")");
        }
        int secim = dogrulayici.tamSayiOku("Büyü seçin: ", 1, liste.size());
        return liste.get(secim - 1);
    }
}