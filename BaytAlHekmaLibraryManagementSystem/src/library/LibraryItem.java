package library;
public abstract class LibraryItem {
    private final int id;
    private final String title;
    private final String typeName;
    private final double dailyRate;
    private int borrowerId;

    public LibraryItem(int id, String title, String typeName, double dailyRate) {
        if (id <= 0) throw new IllegalArgumentException("Item ID must be positive.");
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title cannot be blank.");
        this.id = id;
        this.title = title.trim();
        this.typeName = typeName;
        this.dailyRate = dailyRate;
        this.borrowerId = 0;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getTypeName() { return typeName; }
    public double getDailyRate() { return dailyRate; }
    public int getBorrowerId() { return borrowerId; }
    public boolean isAvailable() { return borrowerId == 0; }

    public void borrowBy(int memberId) {
        if (isAvailable() && memberId > 0) {
            this.borrowerId = memberId;
        }
    }

    public void returnBy(int memberId) {
        if (!isAvailable() && this.borrowerId == memberId) {
            this.borrowerId = 0;
        }
    }
    public abstract double calculateLateFee(int daysLate) ;
    public abstract String getExtraDetail();

    public String getSummary() {
        String extra = getExtraDetail();
        String extraPart = extra.isEmpty() ? "" : " | " + extra;
        String status = isAvailable() ? "Available" : "Borrowed by ID: " + borrowerId;
        return String.format("%s | ID: %d | Title: %s%s | Status: %s",
                typeName, id, title, extraPart, status);
    }
}

