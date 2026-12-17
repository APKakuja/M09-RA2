public class Forquilla {

    public static final int LLIURE = -1;

    private final int numero;      
    private int propietari;     

    public Forquilla(int numero) {
        this.numero = numero;
        this.propietari = LLIURE;
    }


    public int getNumero() {
        return numero;
    }

    public synchronized int getPropietari() {
        return propietari;
    }

    public synchronized void setPropietari(int propietari) {
        this.propietari = propietari;
        if (propietari == LLIURE) {
            notifyAll();
        }
    }

    public synchronized boolean isEnUs() {
        return propietari != LLIURE;
    }

    public synchronized void agafar(int id) throws InterruptedException {
        while (propietari != LLIURE) {
            wait();
        }
        propietari = id;
    }

    public synchronized boolean intentarAgafar(int id) {
        if (propietari != LLIURE) {
            return propietari == id;
        }
        propietari = id;
        return true;
    }

    public synchronized void esperarAlliberament(long millis) throws InterruptedException {
        if (propietari != LLIURE) {
            wait(millis);
        }
    }

    public synchronized void deixar(int id) {
        if (propietari == id) {
            propietari = LLIURE;
            notifyAll();
        }
    }
}
