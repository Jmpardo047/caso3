package threads;

import buzones.BuzonLimitado;
import model.Event;

public class Server extends Thread {
    private BuzonLimitado buzonConsolidacion;

    public Server(BuzonLimitado buzonConsolidacion) {
        this.buzonConsolidacion = buzonConsolidacion;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Event e = buzonConsolidacion.retirar();
                if (e.esFin()) break;
                int tiempo = 100 + (int)(Math.random() * 901);
                Thread.sleep(tiempo);
                System.out.println("Evento procesado: " + e.getId());
            }
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }
}
