import java.awt.*;

public class NPCJugador extends Jugador{

    String rol;

    public NPCJugador(int x,int y,Color color,String nombre,boolean rayas,String rol){

        super(x,y,color,nombre,rayas);
        this.rol=rol;

    }

    public void comportamiento(Pelota pelota){

        if(rol.equals("defensa")){

            if(pelota.x < 500){

                seguirPelota(pelota);

            }

        }

        if(rol.equals("medio")){

            seguirPelota(pelota);

        }

        if(rol.equals("delantero")){

            if(pelota.x > 300){

                seguirPelota(pelota);

            }

        }

        limitarCancha();

    }

    private void seguirPelota(Pelota pelota){

        if(pelota.x > x) x+=1;
        if(pelota.x < x) x-=1;

        if(pelota.y > y) y+=1;
        if(pelota.y < y) y-=1;

    }

    private void limitarCancha(){

        if(x<60) x=60;
        if(x>930) x=930;

        if(y<60) y=60;
        if(y>530) y=530;

    }

}