public class Chat extends Felin {
    public Chat() {

    }
    public Chat(String col, int pds) {
        this.couleur = col;
        this.poids = pds;
    }

    void crier() {
        System.out.println("Je miaule sur les toits !");
    }
}