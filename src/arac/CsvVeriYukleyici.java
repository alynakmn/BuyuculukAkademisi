package arac;

import alan.buyu.*;
        import alan.karakter.*;
        import depo.BuyuDeposu;
import depo.OgrenciDeposu;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Map;

public class CsvVeriYukleyici {

    public void ogrencileriYukle(String dosyaYolu, OgrenciDeposu depo, Map<String, Hane> haneler) {
        Path yol = Path.of(dosyaYolu);
        if (!Files.exists(yol)) {
            System.out.println("Uyarı: " + dosyaYolu + " bulunamadı, öğrenci yüklenmedi.");
            return;
        }
        try (BufferedReader okuyucu = Files.newBufferedReader(yol, StandardCharsets.UTF_8)) {
            String satir;
            int satirNo = 0;
            while ((satir = okuyucu.readLine()) != null) {
                satirNo++;
                if (satirNo == 1 && satir.startsWith("\uFEFF")) satir = satir.substring(1);
                if (satirNo == 1 && satir.toLowerCase(Locale.ROOT).startsWith("id,")) continue;
                if (satir.isBlank()) continue;
                try {
                    String[] p = satir.split(",");
                    if (p.length != 5) {
                        throw new IllegalArgumentException("5 sütun bekleniyor.");
                    }
                    String id = p[0].strip();
                    String ad = p[1].strip();
                    int mana = Integer.parseInt(p[2].strip());
                    String haneAdi = p[3].strip();
                    int sinifYili = Integer.parseInt(p[4].strip());

                    Hane hane = haneler.computeIfAbsent(haneAdi, Hane::new);
                    Asa varsayilanAsa = new Asa("Meşe", "Anka Tüyü", 5);
                    depo.kaydet(new OgrenciBuyucu(id, ad, mana, hane, varsayilanAsa, null, sinifYili));
                } catch (Exception e) {
                    System.out.println(dosyaYolu + " satır " + satirNo + " atlandı: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Öğrenci CSV okuma hatası: " + e.getMessage());
        }
    }

    public void buyuleriYukle(String dosyaYolu, BuyuDeposu depo) {
        Path yol = Path.of(dosyaYolu);
        if (!Files.exists(yol)) {
            System.out.println("Uyarı: " + dosyaYolu + " bulunamadı, büyü yüklenmedi.");
            return;
        }
        try (BufferedReader okuyucu = Files.newBufferedReader(yol, StandardCharsets.UTF_8)) {
            String satir;
            int satirNo = 0;
            while ((satir = okuyucu.readLine()) != null) {
                satirNo++;
                if (satirNo == 1 && satir.startsWith("\uFEFF")) satir = satir.substring(1);
                if (satirNo == 1 && satir.toLowerCase(Locale.ROOT).startsWith("tur,")) continue;
                if (satir.isBlank()) continue;
                try {
                    String[] p = satir.split(",");
                    if (p.length != 5) {
                        throw new IllegalArgumentException("5 sütun bekleniyor.");
                    }
                    String tur = p[0].strip().toUpperCase(Locale.ROOT);
                    String ad = p[1].strip();
                    String element = p[2].strip();
                    int manaBedeli = Integer.parseInt(p[3].strip());
                    int guc = Integer.parseInt(p[4].strip());

                    Buyu buyu = switch (tur) {
                        case "SALDIRI" -> new SaldiriBuyusu(ad, element, manaBedeli, guc);
                        case "SAVUNMA" -> new SavunmaBuyusu(ad, element, manaBedeli, guc);
                        case "IYILESTIRME" -> new IyilestirmeBuyusu(ad, element, manaBedeli, guc);
                        default -> throw new IllegalArgumentException("Bilinmeyen büyü türü: " + tur);
                    };
                    depo.kaydet(buyu);
                } catch (Exception e) {
                    System.out.println(dosyaYolu + " satır " + satirNo + " atlandı: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Büyü CSV okuma hatası: " + e.getMessage());
        }
    }
}