package threads;

import buzones.BuzonLimitado;
import model.Event;

public class Clasifier extends Thread {
    
    private BuzonLimitado buzonClasificacion;
    private BuzonLimitado[] buzonesConsolidacion;
    private static int activos;
    private static Object lock = new Object();

    public Clasifier(BuzonLimitado buzonClasificacion, BuzonLimitado[] buzonesConsolidacion) {
        this.buzonClasificacion = buzonClasificacion;
        this.buzonesConsolidacion = buzonesConsolidacion;
    }

    public static void setActivos(int nc) {
        activos = nc;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Event e = buzonClasificacion.retirar();
                
                if (e.esFin()) break;
                buzonesConsolidacion[e.getTipo() - 1].enter(e);

            }
            synchronized (lock) {
                activos--;
                if (activos == 0) {
                    for (BuzonLimitado b : buzonesConsolidacion) {
                        b.enter(new Event());
                    }
                }
            }
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }

}
