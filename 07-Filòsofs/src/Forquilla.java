public class Forquilla {

    private int numero;
    private Boolean inUse;

    public Forquilla(Boolean inUse, int numero) {
        this.inUse = inUse;
        this.numero = numero;
    }

    public Forquilla() {
        this(false, 0);
    }


    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Boolean getInUse() {
        return inUse;
    }

    public void setInUse(Boolean inUse) {
        this.inUse = inUse;
    }

}