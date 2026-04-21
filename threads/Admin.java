package threads;


import buzones.BuzonIlimitado;
import buzones.BuzonLimitado;
import model.Event;

public class Admin extends Thread {
    private BuzonIlimitado buzonAlertas;
    private BuzonLimitado buzonClasificacion;
    private int nc;

    public Admin(BuzonIlimitado buzonAlertas, BuzonLimitado buzonClasificacion, int nc) {
        this.buzonAlertas = buzonAlertas;
        this.buzonClasificacion = buzonClasificacion;
        this.nc = nc;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Event e;
                while ((e = buzonAlertas.tryRetirar()) == null) {
                    Thread.yield();
                }

                if(e.esFin()){
                    for (int i = 0; i < nc; i++) {
                        buzonClasificacion.enter(new Event());
                    }
                    break;
                }

                int randomInt = (int)(Math.random() * 21);
                if (randomInt % 4 == 0) {
                    buzonClasificacion.enter(e);
                }
                else {
                    System.out.println("Alerta: " + e.getId() + "evento ofensivo descartado");
                }

            }
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }
}
