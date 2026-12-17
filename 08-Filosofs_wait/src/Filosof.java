public class Filosof extends Thread {

    private final String nom;
    private final int id;
    private final Forquilla esquerra;
    private final Forquilla dreta;
    private int gana;

    public Filosof(int id, Forquilla esquerra, Forquilla dreta) {
        this.id = id;
        this.nom = "Fil" + id;
        this.esquerra = esquerra;
        this.dreta = dreta;
        this.gana = 0;
    }

    public String getNom() {
        return nom;
    }

    public Forquilla getForquillaEsquerra() {
        return esquerra;
    }

    public Forquilla getForquillaDreta() {
        return dreta;
    }

    public boolean agafarForquillaEsquerra() {
        System.out.println(nom + " intenta agafar forquilla esquerra");
        return esquerra.intentarAgafar(id);
    }

    public boolean agafarForquillaDreta() {
        return dreta.intentarAgafar(id);
    }

    public void agafarForquilles() throws InterruptedException {
        while (true) {
            Forquilla forquillaOcupada;
            if (agafarForquillaEsquerra()) {
                if (agafarForquillaDreta()) {
                    System.out.println(nom + " té forquilles esq(" + esquerra.getNumero()
                            + ") dreta(" + dreta.getNumero() + ") i gana:" + gana);
                    return;
                }
                esquerra.deixar(id);
                forquillaOcupada = dreta;
            } else {
                forquillaOcupada = esquerra;
            }

            String costat = forquillaOcupada == esquerra ? "esq" : "dreta";
            System.out.println(nom + " espera forquilla " + costat + " en mans de:"
                    + forquillaOcupada.getPropietari());
            forquillaOcupada.esperarAlliberament(500 + (long) (Math.random() * 501));
        }
    }

    public void deixarForquilles() {
        esquerra.deixar(id);
        dreta.deixar(id);
        System.out.println(nom + " ha acabat de menjar");
    }


    private void pensar() throws InterruptedException {
        System.out.println(nom + " pensant");
        Thread.sleep(1000 + (long) (Math.random() * 1001));
    }

    private void menjar() throws InterruptedException {
        agafarForquilles();
        try {
            System.out.println(nom + " menja");
            Thread.sleep(1000 + (long) (Math.random() * 1001));
        } finally {
            deixarForquilles();
        }
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            try {
                pensar();
                menjar();
            } catch (InterruptedException e) {
                interrupt();
            }
        }
    }
}