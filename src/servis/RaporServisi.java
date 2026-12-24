package servis;

import alan.akademi.Duello;
import alan.arayuzler.Raporlanabilir;
import alan.karakter.Hane;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class RaporServisi implements Raporlanabilir {
    private final List<Hane> haneler;
    private final BuyuYapmaServisi buyuServisi;
    private final DuelloServisi duelloServisi;

    public RaporServisi(List<Hane> haneler, BuyuYapmaServisi buyuServisi, DuelloServisi duelloServisi) {
        this.haneler = haneler;
        this.buyuServisi = buyuServisi;
        this.duelloServisi = duelloServisi;
    }

    @Override
    public String ozetOlustur() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== BÜYÜCÜLÜK AKADEMİSİ RAPORU ===\n\n");

        sb.append("1) Hane Puan Sıralaması:\n");
        List<Hane> siraliHaneler = new ArrayList<>(haneler);
        siraliHaneler.sort((a, b) -> Integer.compare(b.getToplamPuan(), a.getToplamPuan()));
        for (int i = 0; i < siraliHaneler.size(); i++) {
            sb.append("   ").append(i + 1).append(". ").append(siraliHaneler.get(i).ozetOlustur()).append("\n");
        }

        sb.append("\n2) En Çok Kullanılan Büyüler:\n");

        Map<String, Integer> kullanimlar = buyuServisi.getKullanimSayilari();
        List<String> buyuAdlari = new ArrayList<>(kullanimlar.keySet());
        buyuAdlari.sort((a, b) -> Integer.compare(kullanimlar.get(b), kullanimlar.get(a)));
        if (buyuAdlari.isEmpty()) {
            sb.append("   Henüz büyü kullanılmadı.\n");
        } else {
            for (String buyuAdi : buyuAdlari) {
                sb.append("   - ").append(buyuAdi).append(": ").append(kullanimlar.get(buyuAdi)).append(" kez\n");
            }
        }

        sb.append("\n3) Düello Kazananları:\n");
        boolean tamamlananVar = false;
        for (Duello d : duelloServisi.duellolariListele()) {
            if (d.tamamlandiMi()) {
                tamamlananVar = true;
                sb.append("   - ").append(d.getId()).append(": ")
                        .append(d.getBirinciBuyucu().getAd()).append(" vs ")
                        .append(d.getIkinciBuyucu().getAd())
                        .append(" -> Kazanan: ").append(d.getKazanan().getAd()).append("\n");
            }
        }
        if (!tamamlananVar) {
            sb.append("   Henüz tamamlanan düello yok.\n");
        }
        return sb.toString();
    }

    public void dosyayaYaz(String dosyaYolu) {
        try {
            Files.writeString(Path.of(dosyaYolu), ozetOlustur(), StandardCharsets.UTF_8);
            System.out.println("Rapor kaydedildi: " + dosyaYolu);
        } catch (IOException e) {
            System.out.println("Rapor dosyaya yazılamadı: " + e.getMessage());
        }
    }
}