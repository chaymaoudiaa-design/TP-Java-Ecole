
package ecole;

public class Main {
    public static void main(String[] args) {

        Etudiant e1 = new Etudiant("oudiaa", "chaima", "chaima@gmail.com", "E001");
        Etudiant e2 = new Etudiant("zouai", "sara", "sara@gmail.com", "E002");
        e1.ajouterNote(15);
        e1.ajouterNote(17);
        e2.ajouterNote(12);
        e2.ajouterNote(14);
        Enseignant p1 = new Enseignant("asma", "Ben Ali", "asma@gmail.com", "Informatique", 20);
        Enseignant p2 = new Enseignant("chahed", "rezgui", "chahed@gmail.com", "Gestion", 18);

        Personne[] personnes = {e1, e2, p1, p2};

        for (int i = 0; i < personnes.length; i++) {

            personnes[i].afficherInfos();}}}
