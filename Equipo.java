import java.awt.*;
import java.util.ArrayList;

public class Equipo{

    String nombre;

    ArrayList<NPCJugador> jugadores = new ArrayList<>();

    public Equipo(String nombre){

        this.nombre=nombre;

    }

    public void agregarJugador(NPCJugador j){

        jugadores.add(j);

    }

    public void dibujar(Graphics g){

        for(NPCJugador j : jugadores){

            j.dibujar(g);

        }

    }

}