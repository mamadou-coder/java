public class Loup extends Canin {
    public Loup() {

    }
    public Loup(String col, int pds) {
        this.couleur = col;
        this.poids = pds;
    }

    void crier() {
        System.out.println("Je hurle à la Lune en faisant ouhouh !");
    }
}