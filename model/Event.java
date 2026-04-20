package model;

public class Event {
    private String id;
    private int tipo;
    private boolean finFlag;

    public Event(String id, int tipo) {
        this.id = id;
        this.tipo = tipo;
        this.finFlag = false;
    }

     public Event() {
        this.finFlag = true;
    }

    public String getId() {
        return id;
    }

    public int getTipo() {
        return tipo;
    }

    public boolean esFin() {
        return finFlag;
    }

    @Override
    public String toString() {
        if (finFlag) return "[Evento terminado]";
        return "[Evento id=" + id + " tipo=" + tipo + "]";
    }

}
