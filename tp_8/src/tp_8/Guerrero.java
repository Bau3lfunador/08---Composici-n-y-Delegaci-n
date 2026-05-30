package tp_8;

public class Guerrero {

    private String nombre;
    private Posicion posicion;
    private Arma arma;
    private Armadura armadura;

    private double nivelDanioBase;
    private double vitalidad;

    public Guerrero(String nombre,
                    double x,
                    double y,
                    double nivelDanioBase,
                    double vitalidad) {

        this.nombre = nombre;
        this.posicion = new Posicion(x, y);
        this.nivelDanioBase = nivelDanioBase;
        this.vitalidad = vitalidad;
    }

    public String getNombre() {
        return nombre;
    }

    public double getX() {
        return posicion.getX();
    }

    public double getY() {
        return posicion.getY();
    }

    public void setX(double x) {
        posicion.setX(x);
    }

    public void setY(double y) {
        posicion.setY(y);
    }

    public void mueve(double incrementoX, double incrementoY) {
        posicion.mover(incrementoX, incrementoY);
    }

    public double getNivelDanio() {
        if (arma != null) {
            return arma.getNivelDanio();
        }
        return nivelDanioBase;
    }

    public double getNivelDefensa() {
        if (armadura != null) {
            return armadura.getPorcentajeDefensa();
        }
        return 0;
    }

    public double getVitalidad() {
        return vitalidad;
    }

    public void equiparArma(Arma arma) {
        this.arma = arma;
    }

    public void equiparArmadura(Armadura armadura) {
        this.armadura = armadura;
    }

    public void recibirDanio(double danio) {

        if (armadura != null) {

            double absorbido =
                    danio * (armadura.getPorcentajeDefensa() / 100.0);

            double danioReal = danio - absorbido;

            vitalidad -= danioReal;

            armadura.desgastar(5);

        } else {
            vitalidad -= danio;
        }

        if (vitalidad < 0) {
            vitalidad = 0;
        }
    }

    public void atacar() {
        if (arma != null) {
            arma.romper();
        }
    }
}