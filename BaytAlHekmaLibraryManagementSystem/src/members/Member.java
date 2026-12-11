package members;
public abstract class Member {
    private final int id;
    private String name;
    private final String typeName;
    private final int borrowingLimit;
    private int heldCount;

    public Member(int id, String name, String typeName, int borrowingLimit) {
        if (id <= 0) {
            throw new IllegalArgumentException("Membership ID must be positive.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        if (typeName == null || typeName.isBlank()) {
            throw new IllegalArgumentException("Type name cannot be blank.");
        }
        if (borrowingLimit <= 0) {
            throw new IllegalArgumentException("Borrowing limit must be positive.");
        }

        this.id = id;
        this.name = name.trim();
        this.typeName = typeName;
        this.borrowingLimit = borrowingLimit;
        this.heldCount = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTypeName() {
        return typeName;
    }

    public int getBorrowingLimit() {
        return borrowingLimit;
    }

    public int getHeldCount() {
        return heldCount;
    }

    // Borrowing operations
    public boolean canBorrow() {
        return heldCount < borrowingLimit;
    }

    public void addBorrowed() {
        if (canBorrow()) {
            heldCount++;
        }
    }

    public void removeBorrowed() {
        if (heldCount > 0) {
            heldCount--;
        }
    }

    public String getExtraDetail() {
        return "";
    }

    public String getSummary() {
        String extra = getExtraDetail();
        String extraPart = extra.isEmpty() ? "" : " | " + extra;
        return String.format("%s | ID: %d | Name: %s%s | Held: %d/%d",
                typeName, id, name, extraPart, heldCount, borrowingLimit);
    }
}
