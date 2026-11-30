import  java.util.ArrayList;
public class Equipo {
    private ArrayList<Personaje> personajes;
    public Equipo(){
        personajes = new ArrayList<>();
    }
    public void agregarPersonaje(Personaje personaje) {

        if (personaje != null) {
            personajes.add(personaje);
        }
    }

    public void mostrarPersonajes() {

        for (int i = 0; i < personajes.size(); i++) {
            System.out.println((i + 1) + ". " + personajes.get(i));
        }
    }

    public ArrayList<Personaje> getPersonajes() {
        return new ArrayList<>(personajes);
    }

}
