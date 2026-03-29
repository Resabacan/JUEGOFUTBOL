import javax.swing.*;

public class JuegoFutbol {

    public static void main(String[] args){

        JFrame ventana = new JFrame("Pachuca vs Cruz Azul - Estadio Hidalgo");

        Campo campo = new Campo();

        ventana.add(campo);

        ventana.setSize(1300,700);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setVisible(true);
    }
}