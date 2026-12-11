package library;

public class Book extends  LibraryItem{
    private static final String TYPE_NAME ="Book";
    private String author;
    private static final double DAILY_LATE_FEE=0.050;


    public Book(int id, String title, String author) {
        super(id, title, TYPE_NAME, 0.50);
        if (author == null || author.isBlank()) throw new IllegalArgumentException("Author cannot be blank.");
        this.author = author.trim();
    }

    @Override
    public String getExtraDetail() {
        return "Author: " + author;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return DAILY_LATE_FEE *daysLate;
    }
}
