public class Main{
    public static void main(String[] args)
    {
        /*Ville V = new Ville("Lyon", 654, "France");
        Ville V2 = new Ville("Lille", 123, "France");
        System.out.println(V.comparer(V2));
        System.out.println(V.decrisToi());

        Capitale cap = new Capitale("Paris", 1000, "France", "La Tour Eiffel");

        System.out.println(cap.decrisToi()); */
        try {
            Ville v = new Ville("Rennes", 1200, "France");
            System.out.println(v.decrisToi());
        } catch (NombreHabitantException e) {}
    }
}