public class FineCalculator {

    public double calculateFine(int daysOverdue) {
        if (daysOverdue <= 3) {
            return 0;
        }
        double fine = (daysOverdue - 3) * 0.75;
        if (fine > 15) {
            fine = 15;
        }
        return fine;
    }
}
