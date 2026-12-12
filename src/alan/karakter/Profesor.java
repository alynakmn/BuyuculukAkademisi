package alan.karakter;

public class Profesor extends Buyucu {
    private final String verdigiDers;

    public Profesor(String id, String ad, int maksimumMana, Hane hane, Asa asa, EvcilHayvan evcilHayvan, String verdigiDers) {
        super(id, ad, maksimumMana, hane, asa, evcilHayvan);
        this.verdigiDers = verdigiDers;
    }

    public void puanVer(Hane hedefHane, int puan) {
        if (hedefHane != null) {
            hedefHane.puanEkle(puan);
        }
    }

    public void puanVer(Hane hedefHane, int puan, String sebep) {
        puanVer(hedefHane, puan);
        System.out.println(getAd() + ", " + hedefHane.getAd() + " hanesine +" + puan + " puan verdi. Sebep: " + sebep);
    }

    public String getVerdigiDers() { return verdigiDers; }

    @Override
    public String rolBilgisiGetir() {
        return "Profesör (" + verdigiDers + ") - " + getAd();
    }
}