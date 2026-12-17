import java.util.Scanner;

public class Juego {
    private final Scanner teclado;

    public Juego(Scanner teclado) {
        this.teclado = teclado;
    }

    public boolean jugar(Partida partida) {
        while (!partida.ganada() && !partida.perdida()) {
            mostrar(partida);
            if (!partida.probar(pedirLetra())) {
                System.out.println("Esa letra ya la has dicho.");
            }
        }
        mostrar(partida);
        if (partida.ganada()) {
            System.out.println("¡Victoria!");
        } else {
            System.out.println("Derrota. La palabra era " + partida.getPalabra());
        }
        return partida.ganada();
    }

    private void mostrar(Partida partida) {
        Horca.dibujar(partida.getErrores());
        System.out.println(partida.palabraOculta());
        System.out.println("Errores: " + partida.getErrores() + "/" + Partida.MAX_ERRORES
                + "   Letras usadas: " + partida.getUsadas());
    }
    private char pedirLetra() {
        while (true) {
            System.out.print("Letra: ");
            String texto = teclado.nextLine().trim().toUpperCase();
            if (texto.length() == 1 && Character.isLetter(texto.charAt(0))) {
                return texto.charAt(0);
            }
            System.out.println("Escribe una sola letra.");
        }
    }
}