package arac;

public class IdUretici {
    private int ogrenciSayac = 1;
    private int duelloSayac = 1;

    public String yeniOgrenciId() {
        return String.format("OGR-%02d", ogrenciSayac++);
    }

    public String yeniDuelloId() {
        return String.format("DUE-%02d", duelloSayac++);
    }
}