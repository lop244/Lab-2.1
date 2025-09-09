import java.util.Random;

public class Tablero {

    private final Ficha[][] fichas;
    private final int dimension;
    private int paresRestantes;

    private static final String[] CARAS_DISPONIBLES = {
            "😎", "🤓", "😂", "😜", "😇", "😍", "🥳", "😱",
            "😤", "😡", "🥶", "🤯", "🤠", "🤡", "😈", "👹",
            "👻", "👽", "🤖", "🎃", "🧠", "🔥", "💯", "✅"
    };

    public Tablero(int dimension) {
        this.dimension = dimension;
        this.fichas = new Ficha[dimension][dimension];
        this.paresRestantes = (dimension * dimension) / 2;
        
        String[] simbolos = new String[dimension * dimension];
        for (int i = 0; i < paresRestantes; i++) {
            simbolos[i * 2] = CARAS_DISPONIBLES[i];
            simbolos[i * 2 + 1] = CARAS_DISPONIBLES[i];
        }
        
        Random rand = new Random();
        for (int i = simbolos.length - 1; i > 0; i--) {
            int index = rand.nextInt(i + 1);
            String temp = simbolos[index];
            simbolos[index] = simbolos[i];
            simbolos[i] = temp;
        }

        int contador = 0;
        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {
                fichas[i][j] = new Ficha(simbolos[contador]);
                contador++;
            }
        }
    }

    public Ficha getFicha(int fila, int columna) {
        return fichas[fila][columna];
    }
    
    public String generarVistaTablero() {
        StringBuilder sb = new StringBuilder();
        sb.append("   ");
        for (int i = 0; i < dimension; i++) {
            sb.append(" ").append(i).append(" ");
        }
        sb.append("\n");

        for (int i = 0; i < dimension; i++) {
            sb.append(" ").append(i).append(" ");
            for (int j = 0; j < dimension; j++) {
                Ficha ficha = fichas[i][j];
                if (ficha.getEstado().equals("OCULTA")) {
                    sb.append("[?] ");
                } else {
                    sb.append("[").append(ficha.getSimbolo()).append("]");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }
    
    public boolean quedanPares() {
        return paresRestantes > 0;
    }

    public void decrementarPares() {
        this.paresRestantes--;
    }

    // --- MÉTODO AÑADIDO ---
    public int getDimension() {
        return this.dimension;
    }
}