package Src;

public class TestParking {
    public static void main(String[] args) {

        Vehicule[] v = new Vehicule[4];
        v[0] = new Voiture("A1", "Bmw", 4);
        v[1] = new Voiture("B2", "Peugeot", 2);
        v[2] = new Moto("C3", "Yamaha", true);
        v[3] = new Camion("D4", "Volvo", 12000);
        for (Vehicule veh : v) {
            veh.stationner();
            veh.afficher();
            System.out.println("");
        }
        System.out.println("Les voitures");
        for (Vehicule veh : v) {
            if (veh instanceof Voiture) {
                veh.afficher();
            }
        }
        Vehicule x = new Moto("11C22", "Yamaha", true);

        if (x instanceof Voiture) {
            System.out.println("Downcasting réussi !");
        } else {
            System.out.println("Erreur : x n'est pas une Voiture !");
        }
    }
}