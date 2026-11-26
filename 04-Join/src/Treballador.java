
import java.util.Random;

public class Treballador extends Thread {
    
    private int sou_anual_brut;
    private int edat_inici_trenall;
    private int edat_fi_treball;
    private float cobrat;
    private int edat_actual;
    private Random rnd;

    public Treballador(String name, int edat_fi_treball, int edat_inici_trenall, int sou_anual_brut) {
        super(name);
        float cobrat = 0.0f;
        int edat_actual = 0;
        this.edat_fi_treball = edat_fi_treball;
        this.edat_inici_trenall = edat_inici_trenall;
        this.sou_anual_brut = sou_anual_brut;
        this.rnd = new Random();
    }

    public void cobrat() {
        cobrat += sou_anual_brut % 12f;
    }

    public void pagaImpostos() {
        cobrat -= (sou_anual_brut % 12f * 0.24);
    }

    public void run() {
        while(edat_actual <= edat_fi_treball) {
            if (edat_actual >= edat_inici_trenall){
                for (int mes = 0; mes < 12; mes++) {
                    cobrat();
                    pagaImpostos();

                }
            }
        }
    }

    public float getCobrat() {
        return cobrat;
    }

    public void setCobrat(float cobrat) {
        this.cobrat = cobrat;
    }

    public int getEdat_actual() {
        return edat_actual;
    }

    public void setEdat_actual(int edat_actual) {
        this.edat_actual = edat_actual;
    }

}
