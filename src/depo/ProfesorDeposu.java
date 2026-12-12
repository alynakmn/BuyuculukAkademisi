package depo;

import alan.karakter.Profesor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ProfesorDeposu {
    private final List<Profesor> profesorler = new ArrayList<>();

    public void kaydet(Profesor profesor) {
        if (profesor != null) {
            profesorler.add(profesor);
        }
    }

    public Optional<Profesor> idIleBul(String id) {
        return profesorler.stream()
                .filter(p -> p.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    public List<Profesor> tumunuGetir() {
        return Collections.unmodifiableList(profesorler);
    }
}