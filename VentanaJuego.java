import javax.swing.*;

public class VentanaJuego extends JFrame{

public VentanaJuego(){

setTitle("Juego Futbol");
setSize(1000,600);

add(new Campo());

setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

setVisible(true);

}

}