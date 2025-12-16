public class Lion extends Felin {
    public Lion() {

    }
    public Lion(String col, int pds) {
        this.couleur = col;
        this.poids = pds;
    }

    void crier() {
        System.out.println("Je rugis dans la savane !");
    }
}