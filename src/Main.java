import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        SalleDeSport salle = new SalleDeSport();

        Prestation sauna = new Prestation("SAUNA", "Sauna", 5.0);
        Prestation coach = new Prestation("COACH", "Coach", 25.0);
        Prestation serviette = new Prestation("SERV", "Serviette", 2.0);

        Seance yoga = new Seance(1, "Yoga", LocalDateTime.now().plusDays(2), 15);
        Seance boxe = new Seance(2, "Boxe", LocalDateTime.now().minusDays(1), 10);
        Seance zumba = new Seance(3, "Zumba", LocalDateTime.now().plusDays(3), 20);

        Abonnement basic = new AbonnementBasic("ABO1", LocalDate.now(), 12, 30.0);
        Abonnement premium = new AbonnementPremium("ABO2", LocalDate.now(), 12, 50.0, 2);

        Adherent tom = new Adherent(1, "Tom", basic);
        Adherent lea = new Adherent(2, "Lea", premium);

        salle.ajouterAdherent(tom);
        salle.ajouterAdherent(lea);

        Reservation resTom = tom.reserver(yoga);
        resTom.ajouterPrestation(serviette);
        resTom.ajouterPrestation(coach);

        Reservation resLea = lea.reserver(zumba);
        resLea.ajouterPrestation(sauna);

        Reservation resLeaAnnulee = lea.reserver(boxe);
        resLeaAnnulee.annuler();

        System.out.println("--- ADHERENTS ---");
        System.out.println(tom.getNom() + " a un abonnement Basic.");
        System.out.println(lea.getNom() + " a un abonnement Premium.");

        System.out.println("\n--- RESERVATIONS FUTURES DE LEA ---");
        for (Reservation r : lea.reservationsFutures()) {
            System.out.println(r);
        }

        System.out.println("\n--- ADHERENTS AVEC SAUNA ---");
        for (Adherent a : salle.adherentsAvecSauna()) {
            System.out.println(a.getNom());
        }

        System.out.println("\n--- CHIFFRE D'AFFAIRES EXTRA ---");
        System.out.println(salle.chiffreAffairesPrestations() + " euros.");

    }
}