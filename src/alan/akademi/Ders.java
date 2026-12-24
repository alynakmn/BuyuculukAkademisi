package alan.akademi;

import alan.arayuzler.Aranabilir;
import alan.arayuzler.Raporlanabilir;
import alan.karakter.OgrenciBuyucu;
import alan.karakter.Profesor;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

public final class Ders implements Aranabilir, Raporlanabilir {
    private final String kod;
    private final String ad;
    private final Profesor profesor;
    private final Derslik derslik;
    // Anahtar, öğrenci numarasıdır. Büyük ve küçük harf farkı ikinci bir kayıt oluşturmaz.
    private final Map<String, DersKaydi> kayitlar = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    public Ders(String kod, String ad, Profesor profesor, Derslik derslik) {
        if (kod == null || kod.isBlank() || ad == null || ad.isBlank() || profesor == null || derslik == null) {
            throw new IllegalArgumentException("alan.akademi.Ders kodu, adı, profesörü ve dersliği gerekli.");
        }
        this.kod = kod.strip();
        this.ad = ad.strip();
        this.profesor = profesor;
        this.derslik = derslik;
    }

    public void kaydet(OgrenciBuyucu ogrenci) {
        if (ogrenci == null) throw new IllegalArgumentException("Öğrenci gerekli.");
        if (kayitliMi(ogrenci.getId())) throw new IllegalStateException("Öğrenci zaten kayıtlı.");
        if (bosKontenjan() == 0) throw new IllegalStateException("alan.akademi.Derslik dolu.");
        kayitlar.put(ogrenci.getId().strip(), new DersKaydi(ogrenci));
    }

    public boolean kayitliMi(String ogrenciId) {
        return ogrenciId != null && kayitlar.containsKey(ogrenciId.strip());
    }

    private DersKaydi kayitBul(String ogrenciId) {
        if (!kayitliMi(ogrenciId)) throw new IllegalStateException("Öğrenci bu derse kayıtlı değil.");
        return kayitlar.get(ogrenciId.strip());
    }

    private DersKaydi yetkiliKayit(Profesor veren, String ogrenciId) {
        if (veren == null || !profesor.getId().equalsIgnoreCase(veren.getId())) {
            throw new IllegalStateException("Sadece dersin profesörü not verebilir.");
        }
        return kayitBul(ogrenciId);
    }

    public void notVer(Profesor veren, String ogrenciId, double puan) {
        yetkiliKayit(veren, ogrenciId).notVer(puan);
    }

    public void notVer(Profesor veren, String ogrenciId, String sinavAdi, double puan) {
        yetkiliKayit(veren, ogrenciId).notVer(sinavAdi, puan);
    }

    public double ortalamaGetir(String ogrenciId) { return kayitBul(ogrenciId).ortalamaGetir(); }
    public List<Sinav> sinavlariGetir(String ogrenciId) { return kayitBul(ogrenciId).getSinavlar(); }
    public int bosKontenjan() { return derslik.getKapasite() - kayitlar.size(); }

    public List<OgrenciBuyucu> getOgrenciler() {
        List<OgrenciBuyucu> ogrenciler = new ArrayList<>();
        for (DersKaydi kayit : kayitlar.values()) ogrenciler.add(kayit.getOgrenci());
        return List.copyOf(ogrenciler);
    }

    @Override
    public boolean eslesiyorMu(String anahtarKelime) {
        if (anahtarKelime == null || anahtarKelime.isBlank()) return false;
        Locale tr = Locale.forLanguageTag("tr");
        String aranan = anahtarKelime.strip();
        return ad.toLowerCase(tr).contains(aranan.toLowerCase(tr))
                || kod.toLowerCase(Locale.ROOT).contains(aranan.toLowerCase(Locale.ROOT));
    }

    @Override
    public String ozetOlustur() {
        return kod + " • " + ad + " | " + profesor.getAd() + " | " + derslik.getAd()
                + " | Kayıt " + kayitlar.size() + "/" + derslik.getKapasite();
    }

    public String getKod() { return kod; }
    public String getAd() { return ad; }
    public Profesor getProfesor() { return profesor; }
    public Derslik getDerslik() { return derslik; }
}
