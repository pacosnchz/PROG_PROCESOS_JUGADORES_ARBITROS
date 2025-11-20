public class Jugador extends Thread {

    private final int idJugador;
    private final Arbitro arbitro;

    public Jugador(int idJugador, Arbitro arbitro) {
        this.idJugador = idJugador;
        this.arbitro = arbitro;
    }

    @Override
    public void run() {
        while (!arbitro.isAcabado()) {

            synchronized (arbitro) {
                while (!arbitro.esMiTurno(idJugador) && !arbitro.isAcabado()) {
                    try {
                        arbitro.wait();
                    } catch (InterruptedException e) {}
                }

                if (arbitro.isAcabado()) break;

                int numero = 1 + (int)(10 * Math.random());
                arbitro.comprobarJugada(idJugador, numero);
            }

            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {}
        }
    }
}
