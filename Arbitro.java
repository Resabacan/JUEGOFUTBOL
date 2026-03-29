import java.awt.*;

public class Arbitro{

    int x=500;
    int y=300;

    public void mover(Pelota pelota){

        if(pelota.x > x) x+=1;
        if(pelota.x < x) x-=1;

        if(pelota.y > y) y+=1;
        if(pelota.y < y) y-=1;

    }

    public void dibujar(Graphics g){

        g.setColor(Color.BLACK);
        g.fillOval(x,y,18,18);

    }

}