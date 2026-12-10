public class Filosof extends Thread {
    
    private int gana = 0;

    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;

    public Filosof(Forquilla forquillaDreta, Forquilla forquillaEsquerra, String name) {
        super(name);
        this.forquillaDreta = forquillaDreta;
        this.forquillaEsquerra = forquillaEsquerra;
    }

    private static void menjar() {

    }

    public void pensar() { 
        try { 
        System.out.println("Filòsof: " + getName() + " pensant");
         Thread.sleep(1000); 
    } catch (InterruptedException e) {} 
    }

    public int getGana() {
        return gana;
    }

    public void setGana(int gana) {
        this.gana = gana;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    

}
