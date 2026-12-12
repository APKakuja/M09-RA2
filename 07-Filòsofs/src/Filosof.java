public class Filosof extends Thread {
    
    private int gana = 0;

    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;

    public Filosof(Forquilla forquillaDreta, Forquilla forquillaEsquerra, String name) {
        super(name);
        this.forquillaDreta = forquillaDreta;
        this.forquillaEsquerra = forquillaEsquerra;
    }

    private void menjar() {
        while (!isInterrupted()) {
            if (Boolean.FALSE.equals(forquillaEsquerra.getInUse())) {
                forquillaEsquerra.setInUse(true);
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra "
                    + forquillaEsquerra.getNumero());

                if (Boolean.FALSE.equals(forquillaDreta.getInUse())) {
                    forquillaDreta.setInUse(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta "
                        + forquillaDreta.getNumero());
                    System.out.println("Filòsof: " + getName() + " menja");

                    try {
                        dormir(1000 + (int) (Math.random() * 1001));
                    } finally {
                        forquillaDreta.setInUse(false);
                        forquillaEsquerra.setInUse(false);
                    }

                    if (!isInterrupted()) {
                        gana = 0;
                        System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
                    }
                    return;
                }

                forquillaEsquerra.setInUse(false);
                System.out.println("Filòsof: " + getName() + " deixa l'esquerra ("
                    + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
            } else {
                System.out.println("Filòsof: " + getName() + " espera (esquerra ocupada)");
            }

            if (!dormir(500 + (int) (Math.random() * 501))) {
                return;
            }
            gana++;
            System.out.println("Filòsof: " + getName() + " gana=" + gana);
        }
    }

    private boolean dormir(long millis) {
        try {
            Thread.sleep(millis);
            return true;
        } catch (InterruptedException e) {
            interrupt();
            return false;
        }
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        dormir(1000 + (int) (Math.random() * 1001));
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            pensar();
            if (!isInterrupted()) {
                menjar();
            }
        }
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
