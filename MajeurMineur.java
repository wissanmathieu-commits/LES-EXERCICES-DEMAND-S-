import java.util.Scanner;

public class MajeurMineur {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Saisie de l'âge
        System.out.print("Entrez votre âge : ");
        int age = scanner.nextInt();

        // Vérification
        if (age >= 18) {
            System.out.println("Vous êtes MAJEUR(E).");
        } else {
            System.out.println("Vous êtes MINEUR(E).");
        }

        scanner.close();
    }
}