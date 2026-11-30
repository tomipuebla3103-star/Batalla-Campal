public class Batalla {
    private Equipo equipo;

    public Batalla(Equipo equipo) {
        this.equipo = equipo;
    }

    public void realizarAtaque(Personaje atacante, Criatura objetivo) {

        if (atacante == null || objetivo == null) {
            System.out.println("Personaje o dragon no encontrado.");
            return;
        }

        if (!atacante.estaVivo()) {
            System.out.println("El personaje esta derrotado.");
            return;
        }

        if (objetivo.getVida() <= 0) {
            System.out.println("El dragon ya fue derrotado.");
            return;
        }

        System.out.println("\n===== ATAQUE AL DRAGON =====");

        atacante.atacar(objetivo);

        System.out.println("\nEstado del dragon:");
        System.out.println(objetivo);

        if (objetivo.getVida() > 0) {

            System.out.println("\n===== CONTRAATAQUE DEL DRAGON =====");

            objetivo.atacar(atacante);

            System.out.println("\nEstado del personaje:");
            System.out.println(atacante);
        }

        if (objetivo.getVida() <= 0) {
            System.out.println("\n¡El dragon fue derrotado!");
        }

        if (!atacante.estaVivo()) {
            System.out.println("\n¡El personaje fue derrotado!");
        }
    }
}
