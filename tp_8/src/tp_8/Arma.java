package tp_8;

public class Arma {
    private String nombre;
    private double nivelDanioInicial;
    private double nivelDanioActual;
    private double porcentajeRotura; 

    public Arma(String nombre, double nivelDanio, double porcentajeRotura) {
        this.nombre = nombre;
        this.nivelDanioInicial = nivelDanio;
        this.nivelDanioActual = nivelDanio;
        this.porcentajeRotura = porcentajeRotura;
    }

    public String getNombre() {
        return nombre;
    }

    public double getNivelDanio() {
        return nivelDanioActual;
    }

    public void romper() {
        nivelDanioActual -= nivelDanioActual * (porcentajeRotura / 100.0);

        if (nivelDanioActual < 0) {
            nivelDanioActual = 0;
        }
    }
}