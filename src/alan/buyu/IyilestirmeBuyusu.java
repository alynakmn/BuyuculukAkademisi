package alan.buyu;

public final class IyilestirmeBuyusu extends Buyu {
    public IyilestirmeBuyusu(String ad, String element, int manaBedeli, int temelGuc) {
        this(ad, element, manaBedeli, temelGuc, false);
    }

    public IyilestirmeBuyusu(String ad, String element, int manaBedeli, int temelGuc, boolean sadeceProfesor) {
        super(ad, element, manaBedeli, temelGuc, sadeceProfesor);
    }

    @Override
    protected void etkiUygula(BuyucuDurumu hedef, int guc) {
        hedef.iyiles(guc);
    }
}
