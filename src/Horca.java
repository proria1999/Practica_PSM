public class Horca {
    private static final String[] FIGURAS = {
        "    |\n    |\n    |",
        " O  |\n    |\n    |",
        " O  |\n |  |\n    |",
        " O  |\n/|  |\n    |",
        " O  |\n/|\\ |\n    |",
        " O  |\n/|\\ |\n/   |",
        " O  |\n/|\\ |\n/ \\ |"
    };

    public static void dibujar(int errores) {
        System.out.println("\n +--+\n |  |");
        System.out.println(FIGURAS[errores]);
        System.out.println("=====");
    }
}