package tp_8;

public class Armadura {
    private String nombre;
    private double porcentajeDefensa; // 100 a 0

    public Armadura(String nombre, double porcentajeDefensa) {
        this.nombre = nombre;
        this.porcentajeDefensa = porcentajeDefensa;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPorcentajeDefensa() {
        return porcentajeDefensa;
    }

    public void desgastar(double cantidad) {
        porcentajeDefensa -= cantidad;

        if (porcentajeDefensa < 0) {
            porcentajeDefensa = 0;
        }
    }
}