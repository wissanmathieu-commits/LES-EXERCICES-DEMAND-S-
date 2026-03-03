import java.util.Scanner;

public class Calculatrice {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Saisie des deux nombres
        System.out.print("Entrez le premier nombre : ");
        double a = scanner.nextDouble();

        System.out.print("Entrez le deuxième nombre : ");
        double b = scanner.nextDouble();

        // Saisie de l'opération
        System.out.print("Entrez l'opération (+, -, *, /) : ");
        String op = scanner.next();

        // Calcul et affichage du résultat
        double resultat;

        switch (op) {
            case "+":
                resultat = a + b;
                System.out.println("Résultat : " + a + " + " + b + " = " + resultat);
                break;
            case "-":
                resultat = a - b;
                System.out.println("Résultat : " + a + " - " + b + " = " + resultat);
                break;
            case "*":
                resultat = a * b;
                System.out.println("Résultat : " + a + " * " + b + " = " + resultat);
                break;
            case "/":
                if (b == 0) {
                    System.out.println("Erreur : Division par zéro impossible !");
                } else {
                    resultat = a / b;
                    System.out.println("Résultat : " + a + " / " + b + " = " + resultat);
                }
                break;
            default:
                System.out.println("Erreur : Opération invalide !");
        }

        scanner.close();
    }
}