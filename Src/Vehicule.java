package Src;
public class  Vehicule {
protected String matricule;
protected String marque;
public Vehicule(String ma,String marq){ 
    matricule=ma;
    marque=marq;
}
public void stationner(){
    System.out.println("le Vehicule se gare dans le parking");
}
    public void afficher(){
              System.out.println("Matricule : " + matricule + ", Marque : " + marque);
    }
}
