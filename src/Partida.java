public class Partida {
    private final String palabra;
    private String usadas = "";
    
    public static final int MAX_ERRORES = 6;
    private int errores = 0;

    public Partida(String palabra) {
        this.palabra = palabra;
    }

    public String palabraOculta() {
        String resultado = "";
        for (char c : palabra.toCharArray()) {
            resultado += (usadas.indexOf(c) >= 0 ? c : '_') + " ";
        }
        return resultado;
    }
    
    public void probar(char letra) {
        usadas += letra;
        if (palabra.indexOf(letra) < 0) {
            errores++;
        }
    }

    public boolean perdida() {
        return errores >= MAX_ERRORES;
    }

    public int getErrores() {
        return errores;
    }

    public String getUsadas() {
        return usadas;
    }
    
    public String getPalabra() {
        return palabra;
    }
    
    public boolean ganada() {
        return !palabraOculta().contains("_");
    }
}