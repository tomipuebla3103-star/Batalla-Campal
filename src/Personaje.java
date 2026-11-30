public abstract class Personaje implements Curable{
    private String nombre;
    private int vida;
    private int ataque;

    public Personaje(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public void recibirDanio(int cantidad) {
        if (cantidad > 0) {
            vida -= cantidad;

            if (vida < 0) {
                vida = 0;
            }
        }
    }

    public boolean estaVivo() {
        return vida > 0;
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

    public abstract void atacar(Criatura objetivo);

    @Override
    public String toString() {
        return nombre + " | Vida: " + vida + " | Ataque: " + ataque;
    }
}
