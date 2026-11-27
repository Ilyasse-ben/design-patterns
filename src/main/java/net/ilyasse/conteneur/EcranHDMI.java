package net.ilyasse.conteneur;

public class EcranHDMI implements HDMI{
    @Override
    public void afficher(String contenu) {
        System.out.println("=== Affichage HDMI ===");
        System.out.println(contenu);
    }
}
