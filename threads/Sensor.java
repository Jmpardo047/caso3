package threads;

import java.util.concurrent.CyclicBarrier;

import buzones.BuzonIlimitado;
import model.Event;

public class Sensor extends Thread {
    private int id;
    private int ns;
    private int base;
    private BuzonIlimitado buzon;
    private CyclicBarrier barrera;

    

    public Sensor(int id, int ns, int base, BuzonIlimitado buzon, CyclicBarrier barrera) {
        this.id = id;
        this.ns = ns;
        this.base = base;
        this.buzon = buzon;
        this.barrera = barrera;
    }

    @Override
    public void run() {
        try {
            barrera.await(); 
            for (int i = 1; i <= base; i++){
                int tipo = (int)(Math.random() * this.ns) + 1;
                buzon.enter(new Event(id + "-" + i, tipo));
                Thread.yield();
            }  
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
