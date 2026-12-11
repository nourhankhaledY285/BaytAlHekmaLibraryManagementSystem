package library;

public class DVD extends LibraryItem{
    private static final String TYPE_NAME="DVD";
private static final double DAILY_LATE_FEE =1.00;
private int durationMinutes;
    public DVD(int id, String title, int durationMinutes) {
        super(id, title, TYPE_NAME, 1.00);
        if (durationMinutes <= 0) throw new IllegalArgumentException("Duration must be positive.");
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String getExtraDetail() {
        return "Duration: " + durationMinutes + " mins";
    }
    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate* DAILY_LATE_FEE;
    }

}
