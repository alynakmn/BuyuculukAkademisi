package alan.karakter;

public class AkademiMuduru extends Profesor {
    private boolean turnuvaOnaylandiMi;

    public AkademiMuduru(String id, String ad, int maksimumMana, Hane hane, Asa asa, EvcilHayvan evcilHayvan, String verdigiDers) {
        super(id, ad, maksimumMana, hane, asa, evcilHayvan, verdigiDers);
        this.turnuvaOnaylandiMi = false;
    }

    public void turnuvayiOnayla() {
        this.turnuvaOnaylandiMi = true;
    }

    public boolean isTurnuvaOnaylandiMi() { return turnuvaOnaylandiMi; }

    @Override
    public String rolBilgisiGetir() {
        return "Akademi Müdürü - " + getAd();
    }
}