import java.awt.*;

public class Pelota{

    int x=500;
    int y=300;

    double dx=0;
    double dy=0;

    public void mover(){

        x+=dx;
        y+=dy;

        dx*=0.98;
        dy*=0.98;

        if(x<50 || x>950) dx*=-1;
        if(y<50 || y>550) dy*=-1;

    }

    public void disparar(int dirX,int dirY){

        dx=dirX*0.3;
        dy=dirY*0.3;

    }

    public void dibujar(Graphics g){

        g.setColor(Color.WHITE);
        g.fillOval(x,y,14,14);

        g.setColor(Color.BLACK);
        g.drawOval(x,y,14,14);

    }

}