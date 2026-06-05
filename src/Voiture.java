public class Voiture {
    String marque;
    String modele;
    int annee;
    String couleur;

    public Voiture(){
        this.marque = "Toyota";
        this.modele = "Land Cruiser";
        this.annee = 2023;
        this.couleur = "Blanche";
    }

    public Voiture(String marque, String modele, int annee, String couleur){
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.couleur = couleur;
    }

    public Voiture(int annee, String marque){
        this.marque = marque;
        this.annee = annee;
    }
}
