//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Voiture maVoiture = new Voiture();
        System.out.println(maVoiture.marque);
        Voiture deuxiemeVoiture = new Voiture();
        System.out.println(deuxiemeVoiture.marque);

        Voiture troisiemeVoiture = new Voiture("Nissan", "Quick", 2025, "Orange");
        System.out.println(troisiemeVoiture.marque);
    }
}