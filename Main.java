import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private Juego juego;
    private final Scanner scanner;

    public Main() {
        this.scanner = new Scanner(System.in);
    }

    public void gestionarSesion() {
        boolean seguirJugando = true;
        System.out.println("--- BIENVENIDO AL JUEGO DE MEMORIA ---");

        while (seguirJugando) {
            iniciarPartida();
            mostrarResultados();

            System.out.println("\n¿Desean jugar otra partida? (si/no)");
            String respuesta = scanner.next().trim().toLowerCase();
            seguirJugando = respuesta.equals("si");
        }
        System.out.println("\n¡Gracias por jugar!");
        scanner.close();
    }

    public void iniciarPartida() {
        int dimension = solicitarDimension();
        juego = new Juego(dimension, "Jugador 1", "Jugador 2");
        
        while (!juego.isTerminado()) {
            mostrarTablero();
            Jugador actual = juego.getJugadorActual();
            System.out.println("Turno de: " + actual.getNombre() + " | Puntuación: " + actual.getPuntuacion());
            
            int fila1 = -1, col1 = -1, fila2 = -1, col2 = -1;
            boolean jugadaValida = false;
            
            while (!jugadaValida) {
                System.out.println("Seleccione la primera ficha.");
                fila1 = solicitarCoordenada("fila");
                col1 = solicitarCoordenada("columna");

                System.out.println("Seleccione la segunda ficha.");
                fila2 = solicitarCoordenada("fila");
                col2 = solicitarCoordenada("columna");

                String resultado = juego.realizarJugada(fila1, col1, fila2, col2);

                switch (resultado) {
                    case "ACIERTAS":
                        System.out.println("\n¡Felicidades! Encontraste un par. Sigues jugando.");
                        jugadaValida = true;
                        break;
                    case "FALLAS":
                        mostrarTablero();
                        System.out.println("\nNo coinciden. El turno pasa al siguiente jugador.");
                        juego.ocultarFichas(fila1, col1, fila2, col2);
                        jugadaValida = true;
                        break;
                    case "COORDENADA_INVALIDA":
                        System.out.println("Error: Una o más coordenadas están fuera del tablero.");
                        break;
                    case "MISMA_CASILLA":
                        System.out.println("Error: No puedes seleccionar la misma casilla dos veces.");
                        break;
                    case "CASILLA_EMPAREJADA":
                        System.out.println("Error: Una de esas fichas ya fue encontrada. Elige otras.");
                        break;
                }
            }
        }
    }
    
    public void mostrarTablero() {
        System.out.println("\n" + juego.getVistaTablero());
    }
    
    public void mostrarResultados() {
        System.out.println("\n--- ¡JUEGO TERMINADO! ---");
        Jugador ganador = juego.getGanador();
        Jugador[] jugadores = juego.getJugadores();
        
        System.out.println("Puntuación final:");
        System.out.println(jugadores[0].getNombre() + ": " + jugadores[0].getPuntuacion() + " pares.");
        System.out.println(jugadores[1].getNombre() + ": " + jugadores[1].getPuntuacion() + " pares.");
        
        if (ganador != null) {
            System.out.println("\n¡El ganador es " + ganador.getNombre() + "!");
        } else {
            System.out.println("\n¡Es un empate!");
        }
    }

    private int solicitarDimension() {
        int dimension = 0;
        boolean entradaValida = false;
        while (!entradaValida) {
            try {
                System.out.println("\nIngrese el tamaño del tablero (ej. 4 para 4x4):");
                System.out.println("Debe ser un número par entre 2 y 6.");
                dimension = scanner.nextInt();
                if (dimension >= 2 && dimension <= 6 && dimension % 2 == 0) {
                    entradaValida = true;
                } else {
                    System.out.println("Error: El tamaño debe ser 2, 4 o 6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor, ingrese un número válido.");
                scanner.next(); 
            }
        }
        return dimension;
    }
    
    private int solicitarCoordenada(String tipo) {
        int coordenada = -1;
        boolean entradaValida = false;
        while (!entradaValida) {
            try {
                System.out.print("Ingrese " + tipo + ": ");
                coordenada = scanner.nextInt();
                entradaValida = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: Ingrese un número.");
                scanner.next();
            }
        }
        return coordenada;
    }

    public static void main(String[] args) {
        Main programa = new Main();
        programa.gestionarSesion();
    }
}