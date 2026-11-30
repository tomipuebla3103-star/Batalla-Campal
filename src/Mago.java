public class Mago extends Personaje implements RecuperarMana{
    private int mana;

    public Mago(String nombre, int vida, int ataque, int mana) {
        super(nombre, vida, ataque);
        this.mana = mana;
    }

    @Override
    public void atacar(Criatura objetivo) {

        if (mana >= 10) {

            int danio = getAtaque() + 15;

            objetivo.recibirDanio(danio);
            mana -= 50;

            System.out.println(getNombre() + " lanza un hechizo.");
            System.out.println("Daño realizado: " + danio);

        } else {
            System.out.println("No tiene suficiente mana.");
        }
    }

    @Override
    public void recuperarMana(int cantidad) {
        if(mana <= 0){
            mana += cantidad;
        }else{
            mana = 100;
        }
    }

    @Override
    public String toString() {
        return "MAGO | " + super.toString() + " | Mana: " + mana;
    }
}