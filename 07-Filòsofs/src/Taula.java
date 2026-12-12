public class Taula {

    private final Filosof[] comensals;
    private final Forquilla[] forquilles;

    public Taula(int numFilosofs) {
        if (numFilosofs < 2) {
            throw new IllegalArgumentException("La taula necessita almenys dos filòsofs");
        }

        comensals = new Filosof[numFilosofs];
        forquilles = new Forquilla[numFilosofs];

        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla(false, i);
        }

        for (int i = 0; i < numFilosofs; i++) {
            Forquilla esquerra = forquilles[i];
            Forquilla dreta = forquilles[(i + 1) % numFilosofs];
            comensals[i] = new Filosof(dreta, esquerra, "fil" + (i + 10));
        }
    }

    public void showTaula() {
        for (Filosof filosof : comensals) {
            System.out.println("Comensal:" + filosof.getName()
                + " gana:" + filosof.getGana()
                + " dret:" + filosof.getForquillaDreta().getNumero()
                + " esquerra:" + filosof.getForquillaEsquerra().getNumero());
        }
    }

    public void cridaTaula() {
        for (Filosof filosof : comensals) {
            filosof.start();
        }
    }

    public static void main(String[] args) {
        Taula taula = new Taula(4);
        taula.showTaula();
        taula.cridaTaula();
    }
}
