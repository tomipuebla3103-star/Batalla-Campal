public class Guerrero extends Personaje {
      private int fuerza;

    public Guerrero(String nombre, int vida, int ataque, int fuerza) {
        super(nombre, vida, ataque);
        this.fuerza = fuerza;
    }

    @Override
    public void atacar(Criatura objetivo) {

        int danio = getAtaque() + fuerza;

        objetivo.recibirDanio(danio);

        System.out.println(getNombre() + " ataca con su espada.");
        System.out.println("Daño realizado: " + danio);
    }

    @Override
    public String toString() {
        return "GUERRERO | " + super.toString() + " | Fuerza: " + fuerza;
    }
}
