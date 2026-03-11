package TP_0;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Tiempo tiempo = new Tiempo();

        System.out.println("Formato largo: " + tiempo.obtenerFormatoLargo());
        System.out.println("Formato corto: " + tiempo.obtenerFormatoCorto());

        // Version obj anémico
        TiempoVersionAnemico tiempoA = new TiempoVersionAnemico(3, 4, 2020);

        TiempoAnemicoService servicio = new TiempoAnemicoService();

        System.out.println("Formato corto: " + servicio.FormatoCorto(tiempoA));
        System.out.println("Formato largo: " + servicio.FormatoLargo(tiempoA));
    }
}