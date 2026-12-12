package alan.karakter;

public class Asa {
    private final String agacTuru;
    private final String oz;
    private final int gucBonusu;

    public Asa(String agacTuru, String oz, int gucBonusu) {
        this.agacTuru = agacTuru;
        this.oz = oz;
        this.gucBonusu = Math.max(0, gucBonusu);
    }

    public String getAgacTuru() { return agacTuru; }
    public String getOz() { return oz; }
    public int getGucBonusu() { return gucBonusu; }

    @Override
    public String toString() {
        return agacTuru + " (" + oz + ", +" + gucBonusu + " güç)";
    }
}