public class Main {
    public static void main(String[] args){
        //methodes d'un chien
        Chien c = new Chien("roux", 20);
        c.boire();
        c.manger();
        c.deplacement();
        c.crier();
        System.out.println(c.toString());

        System.out.println("---------------------------------------------");

        //les methodes d'interfaces
        c.faireCalin();
        c.faireLebeau();
        c.faireLechouille();
        System.out.println("----------------------------------------------");

        //Utiliser le polymorphisme dans l'interface
        Rintintin r = new Chien();
        r.faireLebeau();
        r.faireCalin();
        r.faireLechouille();



    }
}