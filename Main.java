import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int nJugadores;

        do {
            System.out.print("Introduce número de jugadores (máx 8): ");
            nJugadores = sc.nextInt();
        } while (nJugadores < 1 || nJugadores > 8);

        Arbitro arbitro = new Arbitro(nJugadores);

        // Crear jugadores
        Jugador[] jugadores = new Jugador[nJugadores];

        for (int i = 0; i < nJugadores; i++) {
            jugadores[i] = new Jugador(i + 1, arbitro);
            jugadores[i].start();
        }

        // Esperar a que terminen
        for (int i = 0; i < nJugadores; i++) {
            try {
                jugadores[i].join();
            } catch (InterruptedException e) {}
        }

        System.out.println("Programa finalizado.");
    }
}
