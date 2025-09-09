public class Juego {

    private final Tablero tablero;
    private final Jugador[] jugadores;
    private Jugador jugadorActual;
    private int turnoIndex;

    public Juego(int dimension, String nombreJ1, String nombreJ2) {
        this.tablero = new Tablero(dimension);
        this.jugadores = new Jugador[2];
        this.jugadores[0] = new Jugador(nombreJ1);
        this.jugadores[1] = new Jugador(nombreJ2);
        this.turnoIndex = 0;
        this.jugadorActual = jugadores[0];
    }

    public String realizarJugada(int fila1, int col1, int fila2, int col2) {
        // --- LÍNEA CORREGIDA ---
        int dim = this.tablero.getDimension();
        
        if (fila1 < 0 || fila1 >= dim || col1 < 0 || col1 >= dim ||
            fila2 < 0 || fila2 >= dim || col2 < 0 || col2 >= dim) {
            return "COORDENADA_INVALIDA";
        }
        if (fila1 == fila2 && col1 == col2) {
            return "MISMA_CASILLA";
        }

        Ficha ficha1 = tablero.getFicha(fila1, col1);
        Ficha ficha2 = tablero.getFicha(fila2, col2);

        if (ficha1.getEstado().equals("EMPAREJADA") || ficha2.getEstado().equals("EMPAREJADA")) {
            return "CASILLA_EMPAREJADA";
        }

        ficha1.revelar();
        ficha2.revelar();
        
        if (ficha1.getSimbolo().equals(ficha2.getSimbolo())) {
            ficha1.emparejar();
            ficha2.emparejar();
            jugadorActual.incrementarPuntuacion();
            tablero.decrementarPares();
            return "ACIERTAS";
        } else {
            this.turnoIndex = (this.turnoIndex + 1) % 2;
            this.jugadorActual = this.jugadores[this.turnoIndex];
            return "FALLAS";
        }
    }

    public boolean isTerminado() {
        return !tablero.quedanPares();
    }
    
    public Jugador getGanador() {
        if (jugadores[0].getPuntuacion() > jugadores[1].getPuntuacion()) {
            return jugadores[0];
        } else if (jugadores[1].getPuntuacion() > jugadores[0].getPuntuacion()) {
            return jugadores[1];
        } else {
            return null;
        }
    }
    
    public String getVistaTablero() {
        return tablero.generarVistaTablero();
    }
    
    public Jugador getJugadorActual() {
        return this.jugadorActual;
    }
    
    public Jugador[] getJugadores() {
        return this.jugadores;
    }
    
    public void ocultarFichas(int fila1, int col1, int fila2, int col2) {
        tablero.getFicha(fila1, col1).ocultar();
        tablero.getFicha(fila2, col2).ocultar();
    }
}