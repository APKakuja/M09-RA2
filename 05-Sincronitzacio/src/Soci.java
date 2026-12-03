
import java.util.Random;

public class Soci extends Thread {
    
    private Compte compte;
    private float aportacio = 10f;
    private int esperaMax = 100;
    private int maxAnys = 10;
    private Random random;

    public Soci(Compte compte, Random random) {
        this.compte = compte;
        this.random = random;
    }

    public Compte getCompte() {
        return compte;
    }

 @Override 
    public void run() {

        int totalMesos = maxAnys * 12;

        for (int mes = 0; mes < totalMesos; mes++) {

            if (mes % 2 == 0) {
                compte.setSaldo(compte.getSaldo() + (int) aportacio);
            } else {
                compte.setSaldo(compte.getSaldo() - (int) aportacio);
            }

            try {
                Thread.sleep(random.nextInt(esperaMax));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
}
