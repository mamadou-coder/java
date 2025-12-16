public class Chien extends Canin implements Rintintin {
    public Chien() {

    }
    public Chien(String col, int pds) {
        this.couleur = col;
        this.poids = pds;
    }

    void crier() {
        System.out.println("J'abboie sans raison ! ");
    }
    public void faireCalin() {
        System.out.println("Je te fais un gros Calin");
    }
    public void faireLebeau() {
        System.out.println("Je fais le beau ! ");
    }
    public void faireLechouille() {
        System.out.println("Je fais de grosses lechouilles  ! ");
    }
}