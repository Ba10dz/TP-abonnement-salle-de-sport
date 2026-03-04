import java.time.LocalDate;

public class AbonnementPremium extends Abonnement {
    private int creditsCoach;

    public AbonnementPremium(String ref, LocalDate debut, int mois, double prix, int credits) {
        super(ref, debut, mois, prix);
        this.creditsCoach = credits;
    }

    public boolean permetAccesSauna() {
        return true;
    }

    public int creditsCoachInclus() {
        return creditsCoach;
    }
}