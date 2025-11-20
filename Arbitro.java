public class Arbitro {

    private final int numJugadores;
    private int turno;
    private final int numeroAdivinar;
    private boolean acabado;

    public Arbitro(int numJugadores) {
        this.numJugadores = numJugadores;
        this.turno = 1;  // siempre empieza Jugador1
        this.numeroAdivinar = 1 + (int)(10 * Math.random());
        this.acabado = false;

        System.out.println("Número de jugadores: " + numJugadores);
        System.out.println("NUMERO A ADIVINAR: " + numeroAdivinar);
        System.out.println("EMPIEZA EL JUGADOR: " + turno);
    }

    // Indica si el juego ya acabó
    public synchronized boolean isAcabado() {
        return acabado;
    }

    // Comprueba si es el turno del jugador
    public synchronized boolean esMiTurno(int idJugador) {
        return idJugador == turno;
    }

    // Metodo sincronizado que procesa la jugada
    public synchronized void comprobarJugada(int idJugador, int numeroJugado) {
        if (acabado) return;

        if (idJugador != turno) return;

        System.out.println("Jugador" + idJugador + " dice: " + numeroJugado + " \n -------------------");

        if (numeroJugado == numeroAdivinar) {
            System.out.println("¡Jugador " + idJugador + " gana, adivinó el número!");
            System.out.println("¡SE ACABÓ EL JUEGO!");
            acabado = true;
            notifyAll();
            return;
        }

        // Cambiar turno
        turno++;
        if (turno > numJugadores) {
            turno = 1;
        }

        System.out.println("Le toca a Jug" + turno);
        notifyAll();
    }
}
