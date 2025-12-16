public class Tigre extends Felin {
    public Tigre() {

    }
    public Tigre(String col, int pds) {
        this.couleur = col;
        this.poids = pds;
    }

    void crier() {
        System.out.println("Je grogne très fort !");
    }
}