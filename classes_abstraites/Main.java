public class Main {
    public static void main(String[] args){
        Lion l = new Lion("Blanc", 70);
        l.boire();
        l.manger();
        l.deplacement();
        l.crier();
        System.out.println(l.toString());
    }
}