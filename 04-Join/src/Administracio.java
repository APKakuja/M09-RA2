
public class Administracio {
    
    private static final int NUM_POBLACIO_ACTIVA = 50;
    private Treballador[] poblacio_activa;

    public Administracio(Treballador[] poblacio_activa) {
        this.poblacio_activa = poblacio_activa;

        for (int i = 0; i < NUM_POBLACIO_ACTIVA; i++) {
            poblacio_activa[i] = new Treballador(25000, 20, 65, "Ciutadà-" + (i + 1));
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Treballador[] poblacio = new Treballador[NUM_POBLACIO_ACTIVA];
        Administracio administracio = new Administracio(poblacio);

        for (Treballador treballador : administracio.poblacio_activa) {
            treballador.start();
        }

        for (Treballador treballador : administracio.poblacio_activa) {
            treballador.join();
        }

        for (Treballador treballador : administracio.poblacio_activa) {
            System.out.printf(
                "%s -> edat: %d / total: %.2f%n",
                treballador.getName(),
                treballador.getEdat(),
                treballador.getCobrat()
            );
        }
    }
}

