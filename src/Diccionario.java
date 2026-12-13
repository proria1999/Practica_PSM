public class Diccionario {
    private final String[] palabras = {"PERA", "MANZANA", "PLATANO", "SANDIA", "MELON"};

    public String palabraAlAzar() {
        int posicion = (int) (Math.random() * palabras.length);
        return palabras[posicion];
    }
}