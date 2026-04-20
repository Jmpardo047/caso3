import java.util.concurrent.CyclicBarrier;

import buzones.BuzonIlimitado;
import buzones.BuzonLimitado;
import threads.Admin;
import threads.Broker;
import threads.Clasifier;
import threads.Sensor;
import threads.Server;

public class Main {
    public static void main(String[] args) {
        Config cfg = new Config(args[0]);

        BuzonIlimitado buzonEntrada = new BuzonIlimitado();
        BuzonIlimitado buzonAlertas = new BuzonIlimitado();
        BuzonLimitado buzonClasificacion = new BuzonLimitado(cfg.getTam1());

        BuzonLimitado[] buzonesConsolidacion = new BuzonLimitado[cfg.getNs()];
        for (int i = 0; i < cfg.getNs(); i++) {
            buzonesConsolidacion[i] = new BuzonLimitado(cfg.getTam2());
        }

        int totalEventos = 0;
        for (int i = 1; i <= cfg.getNi(); i++) {
            totalEventos += cfg.getBase() * i;
        }

        Server[] servidores = new Server[cfg.getNs()];
        for (int i = 0; i < cfg.getNs(); i++) {
            servidores[i] = new Server(buzonesConsolidacion[i]);
            servidores[i].start();
        }

        Clasifier.setActivos(cfg.getNc());
        Clasifier[] clasificadores = new Clasifier[cfg.getNc()];
        for (int i = 0; i < cfg.getNc(); i++) {
            clasificadores[i] = new Clasifier(buzonClasificacion, buzonesConsolidacion);
            clasificadores[i].start();
        }

        Admin admin = new Admin(buzonAlertas, buzonClasificacion, cfg.getNc());
        admin.start();

        Broker broker = new Broker(totalEventos, buzonEntrada, buzonClasificacion, buzonAlertas);
        broker.start();

        CyclicBarrier barrera = new CyclicBarrier(cfg.getNi());
        Sensor[] sensores = new Sensor[cfg.getNi()];
        for (int i = 0; i < cfg.getNi(); i++) {
            sensores[i] = new Sensor(i + 1, cfg.getNs(), cfg.getBase(), buzonEntrada, barrera);
            sensores[i].start();
        }

        try {
            for (Sensor s : sensores) s.join();
            broker.join();
            admin.join();
            for (Clasifier c : clasificadores) c.join();
            for (Server s : servidores) s.join();
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }

        System.out.println("Sistema terminado.");
    }
}