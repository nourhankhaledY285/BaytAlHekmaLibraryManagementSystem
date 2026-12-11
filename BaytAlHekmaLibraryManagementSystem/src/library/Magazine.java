package library;

public class Magazine extends LibraryItem {
    private static final String TYPE_NAME ="Magazine";
    private static final double DAILY_LATE_FEE =0.25;
    private int issueNumber;
    public Magazine(int id, String title, int issueNumber) {
        super(id, title,TYPE_NAME , 0.25);
        if (issueNumber <= 0) throw new IllegalArgumentException("Issue number must be positive.");
        this.issueNumber = issueNumber;
    }

    @Override
    public String getExtraDetail() {
        return "Issue: " + issueNumber;
    }
    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate* DAILY_LATE_FEE;
    }
}
