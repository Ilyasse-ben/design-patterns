package net.ilyasse.conteneur;

public class VGAAdapter implements HDMI{
    private EcranVGA ecranVGA;

    public VGAAdapter(EcranVGA ecranVGA) {
        this.ecranVGA = ecranVGA;
    }

    @Override
    public void afficher(String contenu) {
        ecranVGA.afficherVGA(contenu);
    }
}
