//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
void main() {
    Scanner teclado = new Scanner(System.in);

    Guerrero guerrero = new Guerrero("Berserk", 100, 20, 15);
    Mago mago = new Mago("Frieren", 100, 25, 100);
    Arquero arquero = new Arquero("Condori", 100, 25, 50);

    Criatura criatura = new Criatura("Dragon", 100);

    Equipo equipo = new Equipo();

    equipo.agregarPersonaje(guerrero);
    equipo.agregarPersonaje(mago);
    equipo.agregarPersonaje(arquero);

    Batalla batalla = new Batalla(equipo);

    int opcion;

    do {

        System.out.println("\n===== JUEGO POR TURNOS =====");
        System.out.println("1. Mostrar personajes");
        System.out.println("2. Realizar ataque");
        System.out.println("3. Curar personaje");
        System.out.println("4. Mostrar criatura");
        System.out.println("5. Curar criatura");
        System.out.println("6. Salir");

        System.out.print("Seleccione una opcion: ");
        opcion = teclado.nextInt();

        switch (opcion) {

            case 1:

                System.out.println("\n===== PERSONAJES =====");
                equipo.mostrarPersonajes();

                break;

            case 2:

                System.out.println("\n===== REALIZAR ATAQUE =====");

                equipo.mostrarPersonajes();

                System.out.print("Numero del personaje que atacara: ");
                int numeroAtacante = teclado.nextInt();

                if (numeroAtacante >= 1 &&
                        numeroAtacante <= equipo.getPersonajes().size()) {

                    Personaje atacante = equipo.getPersonajes()
                            .get(numeroAtacante - 1);

                    batalla.realizarAtaque(atacante, criatura);

                } else {

                    System.out.println("Numero incorrecto.");
                }

                break;

            case 3:

                System.out.println("\n===== CURAR PERSONAJE =====");

                equipo.mostrarPersonajes();

                System.out.print("Numero del personaje: ");
                int numeroCuracion = teclado.nextInt();

                if (numeroCuracion >= 1 &&
                        numeroCuracion <= equipo.getPersonajes().size()) {

                    Personaje personaje = equipo.getPersonajes()
                            .get(numeroCuracion - 1);

                    System.out.print("Cantidad de curacion: ");
                    int cantidad = teclado.nextInt();

                    personaje.Curable(cantidad);

                    System.out.println("Estado del personaje:");
                    System.out.println(personaje);

                } else {

                    System.out.println("Numero incorrecto.");
                }

                break;

            case 4:

                System.out.println("\n===== CRIATURA =====");
                System.out.println(criatura);

                break;

            case 5:

                System.out.println("\n===== CURAR CRIATURA =====");

                System.out.print("Cantidad de curacion: ");
                int cantidad = teclado.nextInt();

                criatura.Curable(cantidad);

                System.out.println(criatura);

                break;

            case 6:

                System.out.println("Saliendo del juego...");

                break;

            default:

                System.out.println("Opcion incorrecta.");

                break;
        }

    } while (opcion != 6);

    teclado.close();
}
