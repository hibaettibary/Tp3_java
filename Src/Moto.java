package Src;

public class Moto extends Vehicule {
    private boolean avecCasque;
    public Moto(String marq,String ma, boolean avecCasque) {
            super(ma, marq);
            this.avecCasque=avecCasque;
        }
    @Override
    public void stationner() {
     System.out.println("la moto se gare dans une place reservee aux desux-roues");
    }
    @Override
    public void afficher() {
        super.afficher();
    }

}
