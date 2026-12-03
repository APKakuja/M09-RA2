
import java.util.Random;

public class Soci {
    
    private Compte compte;
    private float aportacio = 10f;
    private int esperaMax = 100;
    private Random random;

    public Soci(Compte compte, Random random) {
        this.compte = compte;
        this.random = random;
    }

    public Compte getCompte() {
        return compte;
    }
    
}
