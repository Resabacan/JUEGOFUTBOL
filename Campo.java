import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Campo extends JPanel implements KeyListener,ControlJugador{

Jugador jugador;

Equipo pachuca;
Equipo cruz;

Pelota pelota;

Arbitro arbitro;

int golPachuca=0;
int golCruz=0;

int tiempo=180;

public Campo(){

setFocusable(true);
addKeyListener(this);

jugador = new Jugador(300,300,Color.BLUE,"TU",true);

pelota = new Pelota();

arbitro = new Arbitro();

pachuca = new Equipo("Pachuca");
cruz = new Equipo("Cruz Azul");

crearEquipos();

Timer timer = new Timer(16,e->{

pelota.mover();

for(NPCJugador j : pachuca.jugadores)
j.comportamiento(pelota);

for(NPCJugador j : cruz.jugadores)
j.comportamiento(pelota);

arbitro.mover(pelota);

detectarGol();

tiempo--;

repaint();

});

timer.start();

}

private void crearEquipos(){

pachuca.agregarJugador(new NPCJugador(200,200,Color.BLUE,"Moreno",true,"defensa"));
pachuca.agregarJugador(new NPCJugador(220,300,Color.BLUE,"Cabral",true,"defensa"));
pachuca.agregarJugador(new NPCJugador(250,400,Color.BLUE,"Sanchez",true,"medio"));
pachuca.agregarJugador(new NPCJugador(300,250,Color.BLUE,"Idrissi",true,"medio"));
pachuca.agregarJugador(new NPCJugador(350,350,Color.BLUE,"Rondon",true,"delantero"));

cruz.agregarJugador(new NPCJugador(750,200,new Color(0,90,255),"Antuna",false,"defensa"));
cruz.agregarJugador(new NPCJugador(780,300,new Color(0,90,255),"Rivero",false,"defensa"));
cruz.agregarJugador(new NPCJugador(800,400,new Color(0,90,255),"Rodriguez",false,"medio"));
cruz.agregarJugador(new NPCJugador(850,250,new Color(0,90,255),"Huescas",false,"medio"));
cruz.agregarJugador(new NPCJugador(880,350,new Color(0,90,255),"Sepulveda",false,"delantero"));

}

public void paintComponent(Graphics g){

super.paintComponent(g);

for(int i=0;i<10;i++){

if(i%2==0)
g.setColor(new Color(0,120,0));
else
g.setColor(new Color(0,140,0));

g.fillRect(0,i*60,1000,60);

}

g.setColor(Color.WHITE);
g.drawRect(50,50,900,500);
g.drawLine(500,50,500,550);
g.drawOval(450,250,100,100);

g.drawRect(30,250,20,100);
g.drawRect(950,250,20,100);

jugador.dibujar(g);
pachuca.dibujar(g);
cruz.dibujar(g);

arbitro.dibujar(g);

pelota.dibujar(g);

g.drawString("Pachuca "+golPachuca+" - "+golCruz+" Cruz Azul",420,40);
g.drawString("Tiempo: "+tiempo,470,60);

dibujarMiniMapa(g);

}

private void dibujarMiniMapa(Graphics g){

g.setColor(Color.BLACK);
g.fillRect(820,420,150,120);

g.setColor(Color.GREEN);
g.fillRect(830,430,130,100);

g.setColor(Color.RED);
g.fillOval(830 + jugador.x/8,430 + jugador.y/8,5,5);

}

private void detectarGol(){

if(pelota.x <40 && pelota.y>250 && pelota.y<350){

golCruz++;
reiniciar();

}

if(pelota.x >960 && pelota.y>250 && pelota.y<350){

golPachuca++;
reiniciar();

}

}

private void reiniciar(){

JOptionPane.showMessageDialog(this,"⚽ GOOOOOOL ⚽");

pelota.x=500;
pelota.y=300;

}

public void keyPressed(KeyEvent e){

if(e.getKeyCode()==KeyEvent.VK_W) moverArriba();
if(e.getKeyCode()==KeyEvent.VK_S) moverAbajo();
if(e.getKeyCode()==KeyEvent.VK_A) moverIzquierda();
if(e.getKeyCode()==KeyEvent.VK_D) moverDerecha();

if(e.getKeyCode()==KeyEvent.VK_SPACE){

pelota.disparar(pelota.x-jugador.x,pelota.y-jugador.y);

}

}

public void moverArriba(){ jugador.y-=10; }
public void moverAbajo(){ jugador.y+=10; }
public void moverIzquierda(){ jugador.x-=10; }
public void moverDerecha(){ jugador.x+=10; }

public void keyReleased(KeyEvent e){}
public void keyTyped(KeyEvent e){}

}