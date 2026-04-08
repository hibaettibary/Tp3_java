package Src;

public class Camion extends Vehicule{
private double chargeMax;
    public Camion(String marq,String ma, double chargeMax) {
        super(ma, marq);
        this.chargeMax=chargeMax;
    }
    @Override
    public void stationner() {
        System.out.println("Le camion se gare dans une zone pour vehicules lourds");
    }
    @Override
    public void afficher() {
        super.afficher();
    }
    
}
