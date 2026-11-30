public class Criatura implements Curable {
    private String nombre;
    private int vida;

    public Criatura(String nombre, int vida) {
        this.nombre = nombre;
        this.vida = vida;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public void recibirDanio(int cantidad) {

        if (cantidad > 0) {
            vida -= cantidad;

            if (vida < 0) {
                vida = 0;
            }
        }
    }

    public void atacar(Personaje objetivo) {

        int danio = 20;

        objetivo.recibirDanio(danio);

        System.out.println(nombre + " ataca a " + objetivo.getNombre());
        System.out.println("Daño realizado: " + danio);
    }

    @Override
    public void Curable(int cantidad) {

        if (cantidad > 0 && vida > 0) {
            vida += cantidad;

            if (vida > 100) {
                vida = 100;
            }
        }
    }

    @Override
    public String toString() {
        return nombre + " | Vida: " + vida;
    }
}
