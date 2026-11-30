public class Arquero extends Personaje{

    private int flechas;

    public Arquero(String nombre, int vida, int ataque, int flechas) {
        super(nombre, vida, ataque);
        this.flechas = flechas;
    }

    @Override
    public void atacar(Criatura objetivo) {

        if (flechas > 0) {

            int danio = getAtaque() + 10;

            objetivo.recibirDanio(danio);
            flechas--;

            System.out.println(getNombre() + " dispara una flecha.");
            System.out.println("Daño realizado: " + danio);

        } else {
            System.out.println("No tiene flechas.");
        }
    }

    @Override
    public String toString() {
        return "ARQUERO | " + super.toString() + " | Flechas: " + flechas;
    }
}
