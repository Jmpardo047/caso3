package buzones;

import java.util.LinkedList;
import java.util.Queue;

import model.Event;

public class BuzonIlimitado {
    private Queue<Event> queue = new LinkedList<>();

    public BuzonIlimitado() {
    }
    
    public synchronized void enter(Event e) {
        queue.add(e);
        notifyAll();
    }

    public synchronized Event retirar() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        return queue.poll();
    }
    
    public synchronized Event tryRetirar() {
        return queue.isEmpty() ? null : queue.poll();
    }
}
