import java.util.ArrayList;
import java.util.List;

public class Taula {
    
    private final List<Filosof> comensals = new ArrayList<>();
    private final List<Forquilla> forquilles = new ArrayList<>();

    public Taula(int numFilosofs) {
        if (numFilosofs < 2) {
            throw new IllegalArgumentException("La taula ha de tenir com a mínim dos filòsofs");
        }

        for (int i = 0; i < numFilosofs; i++) {
            forquilles.add(new Forquilla(i));
        }

        for (int i = 0; i < numFilosofs; i++) {
            Forquilla esquerra = forquilles.get(i);
            Forquilla dreta = forquilles.get((i + 1) % numFilosofs);

            comensals.add(new Filosof(i, esquerra, dreta));
        }
    }

    public void showTaula() {
        for (Filosof f : comensals) {
            System.out.println(
                "Comensal:" + f.getNom() +
                " esq:" + f.getForquillaEsquerra().getNumero() +
                " dret:" + f.getForquillaDreta().getNumero()
            );
        }
    }

    public void cridarTaula() {
        for (Filosof f : comensals) {
            f.start();
        }
    }

    public static void main(String[] args) {
        Taula taula = new Taula(5);
        taula.showTaula();
        taula.cridarTaula();
    }
}
