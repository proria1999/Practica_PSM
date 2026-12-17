import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Diccionario diccionario = new Diccionario();
        Juego juego = new Juego(teclado);
        String opcion;

        do {
            System.out.println("\n1) Contra el ordenador   2) Dos jugadores   0) Salir");
            opcion = teclado.nextLine().trim();
            if (opcion.equals("1")) {
                juego.jugar(new Partida(diccionario.palabraAlAzar()));
            } else if (opcion.equals("2")) {
                new Competicion(teclado, juego).jugar();
            }
        } while (!opcion.equals("0"));
    }
}