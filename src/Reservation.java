import java.util.ArrayList;
import java.util.List;

public class Reservation {
    private Seance seance;
    private List<Prestation> prestations;
    private StatutReservation statut;

    public Reservation(Seance seance) {
        this.seance = seance;
        this.prestations = new ArrayList<>();
        this.statut = StatutReservation.CONFIRMEE;
    }

    public void ajouterPrestation(Prestation p) {
        this.prestations.add(p);
    }

    public void annuler() {
        this.statut = StatutReservation.ANNULEE;
    }

    public StatutReservation getStatut() {
        return statut;
    }

    public Seance getSeance() {
        return seance;
    }

    public double coutPrestations() {
        double total = 0;
        for (Prestation p : prestations) {
            total += p.getPrix();
        }
        return total;
    }

    public String toString() {
        return seance.getNom() + " | Statut: " + statut + " | Extra: " + coutPrestations() + "€";
    }
}