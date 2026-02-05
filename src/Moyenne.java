import java.util.Scanner;

public class Moyenne {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double noteDecimale;
        int coefficient;
        final double noteMinimale = 10.0;
        double noteSur100;
        double noteObtenue;
        boolean admis;
        String mention;

        System.out.print("Entrez la note décimale : ");
        noteDecimale = sc.nextDouble();

        System.out.print("Entrez le coefficient : ");
        coefficient = sc.nextInt();

        noteSur100 = (noteDecimale / 20) * 100;
        noteObtenue = noteDecimale * coefficient;

        if (noteDecimale >= noteMinimale) {
            admis = true;

            if (noteDecimale >= 16) {
                mention = "Très Bien";
            } else if (noteDecimale >= 14) {
                mention = "Bien";
            } else if (noteDecimale >= 12) {
                mention = "Assez Bien";
            } else {
                mention = "Passable";
            }

        } else {
            admis = false;
            mention = "Echec";
        }


        System.out.println("\n--- RESULTATS ---");
        System.out.println("Note décimale : " + noteDecimale + "/20");
        System.out.println("Coefficient : " + coefficient);
        System.out.println("Note sur 100 : " + noteSur100);
        System.out.println("Note obtenue : " + noteObtenue + "/" + (20 * coefficient));
        System.out.println("Statut : " + (admis ? "Admis" : "Ajourné"));
        System.out.println("Mention : " + mention);

        sc.close();
    }
}
