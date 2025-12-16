public class Chien extends Canin {
    public Chien() {

    }
    public Chien(String col, int pds) {
        this.couleur = col;
        this.poids = pds;
    }

    void crier() {
        System.out.println("J'abboie sans raison ! ")
    }
}