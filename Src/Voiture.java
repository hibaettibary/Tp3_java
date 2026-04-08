package Src;

public class Voiture extends Vehicule {
private int nbPortes;
    public Voiture( String marq,String ma, int nbPortes) {
        super(ma, marq);
        this.nbPortes=nbPortes;
       
    }
    @Override
    public void stationner() {
    System.out.println("la voiture se gare dans une place standard");
    }
    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Nombre de portes:"+nbPortes);
    }
}
