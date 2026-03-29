import javax.swing.*;

public class Menu{

public static void mostrar(){

String[] opciones={"Jugar","Salir"};

int opcion = JOptionPane.showOptionDialog(null,
"Pachuca vs Cruz Azul\nEstadio Hidalgo",
"Juego Futbol",
JOptionPane.DEFAULT_OPTION,
JOptionPane.INFORMATION_MESSAGE,
null,
opciones,
opciones[0]);

if(opcion==0){

new VentanaJuego();

}else{

System.exit(0);

}

}

}