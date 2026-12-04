public class Organitzador {

    private static final int PLACES_ESDEVENIMENT = 5;
    private static final int NOMBRE_ASSISTENTS = 10;

    public static void main(String[] args) {
        Esdeveniment esdeveniment = new Esdeveniment(PLACES_ESDEVENIMENT);
        Assistent[] assistents = new Assistent[NOMBRE_ASSISTENTS];

        for (int i = 0; i < assistents.length; i++) {
            assistents[i] = new Assistent(esdeveniment);
        }

        for (Assistent assistent : assistents) {
            assistent.start();
        }
    }
}
