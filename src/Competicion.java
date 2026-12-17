import java.util.Scanner;

public class Competicion {
    private final Scanner teclado;
    private final Juego juego;

    public Competicion(Scanner teclado, Juego juego) {
        this.teclado = teclado;
        this.juego = juego;
    }

    public void jugar() {
        Jugador uno = new Jugador(pedirNombre(1));
        Jugador dos = new Jugador(pedirNombre(2));
        Jugador propone = uno;
        Jugador adivina = dos;

        for (int i = 0; i < 5; i++) {
            String palabra = pedirPalabra(propone, adivina);
            juego.jugar(new Partida(palabra));

            Jugador anterior = propone;
            propone = adivina;
            adivina = anterior;
        }
    }

    private String pedirNombre(int numero) {
        System.out.print("Nombre del jugador " + numero + ": ");
        return teclado.nextLine().trim();
    }

    private String pedirPalabra(Jugador propone, Jugador adivina) {
        String palabra = "";
        while (!palabra.matches("[A-Z]+")) {
            System.out.println(propone.getNombre() + ", escribe una palabra sin tildes ni ñ ("
                    + adivina.getNombre() + ", no mires):");
            palabra = teclado.nextLine().trim().toUpperCase();
        }
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
        return palabra;
    }
}