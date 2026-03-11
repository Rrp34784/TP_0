package TP_0;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class TiempoAnemicoService {

    public String FormatoLargo(TiempoVersionAnemico tiempoA) {
        LocalDate fecha = LocalDate.of(tiempoA.getAnio(), tiempoA.getMes(), tiempoA.getDia());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE d 'de' MMMM 'de' yyyy", Locale.of("es"));
        return fecha.format(formatter);
    }

    public String FormatoCorto(TiempoVersionAnemico tiempoA) {
        LocalDate fecha = LocalDate.of(tiempoA.getAnio(), tiempoA.getMes(), tiempoA.getDia());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(formatter);
    }
}