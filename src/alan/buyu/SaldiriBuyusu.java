package alan.buyu;

public final class SaldiriBuyusu extends Buyu {
    public SaldiriBuyusu(String ad, String element, int manaBedeli, int temelGuc) {
        this(ad, element, manaBedeli, temelGuc, false);
    }

    public SaldiriBuyusu(String ad, String element, int manaBedeli, int temelGuc, boolean sadeceProfesor) {
        super(ad, element, manaBedeli, temelGuc, sadeceProfesor);
    }

    @Override
    protected void etkiUygula(BuyucuDurumu hedef, int guc) {
        hedef.hasarAl(guc);
    }
}
