package buzones;

import java.util.LinkedList;
import java.util.Queue;

import model.Event;

public class BuzonLimitado {
     private Queue<Event> queue = new LinkedList<>();
     private int maxSize;


    public BuzonLimitado(int maxSize) {
        this.maxSize = maxSize;
    }

    public synchronized void enter(Event e) throws InterruptedException {
        while (queue.size() == maxSize) {
            wait();
        }
        queue.add(e);
        notifyAll();
    }

    public synchronized boolean enterIfNotFull(Event e) {
        if (queue.size() == maxSize) {
            return false;
        }
        queue.add(e);
        notifyAll();
        return true;
    }

    public synchronized Event retirar() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        Event e = queue.poll();
        notifyAll();
        return e;
    }
}
