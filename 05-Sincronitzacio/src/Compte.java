public class Compte {

    private int saldo;
    private static Compte single_instance = null;
    
    private Compte() {
        this.saldo = 0;
    }

    public static synchronized Compte getInstance() {
        if (single_instance == null) {
             single_instance = new Compte();
              }
         return single_instance;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }
}