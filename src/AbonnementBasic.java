import java.time.LocalDate;

public class AbonnementBasic extends Abonnement {
    public AbonnementBasic(String ref, LocalDate debut, int mois, double prix) {
        super(ref, debut, mois, prix);
    }

    public boolean permetAccesSauna() {
        return false;
    }

    public int creditsCoachInclus() {
        return 0;
    }
}