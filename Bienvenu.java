import java.util.Scanner;

public class Bienvenu {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Saisie des informations
        System.out.print("Entrez votre nom : ");
        String nom = scanner.nextLine();

        System.out.print("Entrez votre prénom : ");
        String prenom = scanner.nextLine();

        System.out.print("Entrez votre âge : ");
        int age = scanner.nextInt();

        // Affichage
        System.out.println("\nBienvenu " + prenom + " " + nom + " ! Vous avez " + age + " ans.");

        scanner.close();
    }
}