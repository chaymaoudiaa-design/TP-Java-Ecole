package ecole;
public class Etudiant extends Personne {

    private String matricule;
    private double[] notes;
    private int nbNotes = 0;

    public Etudiant(String nom, String prenom, String email, String matricule) {
        super(nom, prenom, email);
        this.matricule = matricule;
        notes = new double[10]; }
    public void ajouterNote(double n) {
        if (nbNotes < 10) {
            notes[nbNotes] = n;
            nbNotes++;} }

    public double calculerMoyenne() {
        double somme = 0;
        if (nbNotes == 0) {
            return 0;}
        for (int i = 0; i < nbNotes; i++) {
            somme = somme + notes[i];}

        return somme / nbNotes;
    }

    public String getRole() {
        return "Etudiant";
    }
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Matricule : " + matricule);
        System.out.println("Moyenne : " + calculerMoyenne());}}
