package threads;

import buzones.BuzonIlimitado;
import buzones.BuzonLimitado;
import model.Event;

public class Broker extends Thread {
    
    private BuzonIlimitado buzonEntrada;
    private BuzonLimitado buzonClasificacion;
    private BuzonIlimitado buzonAlertas;
    private int totalEventos;

    public Broker(int totalEventos, BuzonIlimitado buzonEntrada, BuzonLimitado buzonClasificacion, BuzonIlimitado buzonAlertas) {
        this.totalEventos = totalEventos;
        this.buzonEntrada = buzonEntrada;
        this.buzonClasificacion = buzonClasificacion;
        this.buzonAlertas = buzonAlertas;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < totalEventos; i++) {
                Event e = buzonEntrada.retirar();
                int r = (int)(Math.random() * 201);
                if (r % 8 == 0) {
                    buzonAlertas.enter(e);
                } else {
                    buzonClasificacion.enter(e);
                }
            }
            buzonAlertas.enter(new Event());
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }
}
