package tp_8;

public class Main {
    public static void main(String[] args) {

        Guerrero g = new Guerrero(
                "Conan",
                10,
                20,
                15,
                100);

        Arma espada = new Arma(
                "Espada de Acero",
                40,
                10);

        Armadura escudo = new Armadura(
                "Armadura Pesada",
                50);

        g.equiparArma(espada);
        g.equiparArmadura(escudo);

        System.out.println("Daño: " + g.getNivelDanio());

        g.atacar();

        System.out.println(
                "Daño después de usar el arma: "
                + g.getNivelDanio());

        g.recibirDanio(30);

        System.out.println(
                "Vitalidad: " + g.getVitalidad());

        System.out.println(
                "Defensa restante: "
                + g.getNivelDefensa());
    }
}