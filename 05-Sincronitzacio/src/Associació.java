import java.util.Random;

public class Associació {
    

    private int numSocis = 1000;
    private Soci[] socis;

    public Associació() {
        socis = new Soci[numSocis];
        Compte compte = Compte.getInstance();
        Random random = new Random();

        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci(compte, random);
            
        }
    }

    public void iniciaCompteTempsSocis() {
        for (int i = 0; i < numSocis; i++) {
            socis[i].start();
        }
    } 

    public void esperaPeriodeSocis() {
        for (int i = 0; i < numSocis; i++) {
            try {
                socis[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void mostraBalancComptes() {
        System.out.println("Saldo: " + Compte.getInstance().getSaldo() + ",00");
    }

    

}
