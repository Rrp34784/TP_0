package TP_0;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/*Objeto no anemico*/
public class Tiempo {
    private LocalDate fecha;

    public Tiempo() {
        this.fecha = LocalDate.now();
    }

    // Comportamiento dentro del objeto
    public String obtenerFormatoCorto() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(formatter);
    }

    public String obtenerFormatoLargo() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE d 'de' MMMM 'de' yyyy", new java.util.Locale("es"));
        return fecha.format(formatter);
    }
}

/* Consigna:
    Largo, del tipo “Lunes 3 de Abril de 2020”.
    Y otro en formato corto del tipo: “03/04/2020”*/
