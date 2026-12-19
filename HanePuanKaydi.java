package alan.akademi;

import alan.arayuzler.Raporlanabilir;
import alan.karakter.Hane;
import alan.karakter.Profesor;

public final class HanePuanKaydi implements Raporlanabilir {
    private final String profesorAdi;
    private final String haneAdi;
    private final String sebep;
    private final int oncekiPuan;
    private final int yeniPuan;

    public HanePuanKaydi(Profesor profesor, Hane hane, String sebep, int oncekiPuan) {
        if (profesor == null || hane == null || sebep == null || sebep.isBlank() || oncekiPuan < 0) {
            throw new IllegalArgumentException("Puan kaydı eksik veya geçersiz.");
        }
        this.profesorAdi = profesor.getAd();
        this.haneAdi = hane.getAd();
        this.sebep = sebep.strip();
        this.oncekiPuan = oncekiPuan;
        this.yeniPuan = hane.getToplamPuan();
    }

    public String getProfesorAdi() { return profesorAdi; }
    public String getHaneAdi() { return haneAdi; }
    public String getSebep() { return sebep; }
    public int getOncekiPuan() { return oncekiPuan; }
    public int getYeniPuan() { return yeniPuan; }
    public int getDegisim() { return yeniPuan - oncekiPuan; }

    @Override
    public String ozetOlustur() {
        return "%s | %s | %d → %d (%+d) | %s".formatted(
                profesorAdi, haneAdi, oncekiPuan, yeniPuan, getDegisim(), sebep);
    }
}
