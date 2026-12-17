public class Jugador {
    private final String nombre;
    private int victorias = 0;
    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
    
    public int getVictorias() {
        return victorias;
    }

    public void sumarVictoria() {
        victorias++;
    }
}