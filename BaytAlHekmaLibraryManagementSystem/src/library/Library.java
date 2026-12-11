package library;


public class Library {
    private static final int MAX_CAPACITY = 10;

    private final LibraryItem[] items;
    private int itemCount;

    private final members.Member[] members;
    private int memberCount;

    public Library() {
        this.items = new LibraryItem[MAX_CAPACITY];
        this.itemCount = 0;
        this.members = new members.Member[MAX_CAPACITY];
        this.memberCount = 0;
    }

    public boolean addItem(LibraryItem item) {
        if (item == null) {
            System.out.println("Error: Cannot add a null item.");
            return false;
        }
        if (item.getId() <= 0) {
            System.out.println("Error: Item ID must be a positive number.");
            return false;
        }
        if (item.getTitle() == null || item.getTitle().isBlank()) {
            System.out.println("Error: Item title cannot be blank.");
            return false;
        }
        if (itemCount >= MAX_CAPACITY) {
            System.out.println("Error: Item catalogue is full (maximum 10 items).");
            return false;
        }
        if (findItem(item.getId()) != null) {
            System.out.println("Error: An item with ID " + item.getId() + " already exists.");
            return false;
        }

        items[itemCount++] = item;
        return true;
    }

    public boolean registerMember(members.Member member) {
        if (member == null) {
            System.out.println("Error: Cannot register a null member.");
            return false;
        }
        if (member.getId() <= 0) {
            System.out.println("Error: Member ID must be a positive number.");
            return false;
        }
        if (member.getName() == null || member.getName().isBlank()) {
            System.out.println("Error: Member name cannot be blank.");
            return false;
        }
        if (memberCount >= MAX_CAPACITY) {
            System.out.println("Error: Member register is full (maximum 10 members).");
            return false;
        }
        if (findMember(member.getId()) != null) {
            System.out.println("Error: A member with ID " + member.getId() + " already exists.");
            return false;
        }

        members[memberCount++] = member;
        return true;
    }

    public LibraryItem findItem(int id) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getId() == id) {
                return items[i];
            }
        }
        return null;
    }

    public members.Member findMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getId() == id) {
                return members[i];
            }
        }
        return null;
    }

    public boolean borrowItem(int memberId, int itemId) {
        members.Member member = findMember(memberId);
        if (member == null) {
            System.out.println("Borrow failed: Member ID " + memberId + " was not found.");
            return false;
        }

        LibraryItem item = findItem(itemId);
        if (item == null) {
            System.out.println("Borrow failed: Item ID " + itemId + " was not found.");
            return false;
        }

        if (!item.isAvailable()) {
            System.out.println("Borrow failed: Item ID " + itemId + " is already borrowed by member " + item.getBorrowerId() + ".");
            return false;
        }

        if (!member.canBorrow()) {
            System.out.println("Borrow failed: " + member.getName() + " has reached the borrowing limit of " + member.getBorrowingLimit() + " items.");
            return false;
        }

        item.borrowBy(memberId);
        member.addBorrowed();
        return true;
    }

    public double returnItem(int memberId, int itemId, int daysLate) {
        if (daysLate < 0) {
            System.out.println("Return failed: Late days cannot be negative.");
            return -1;
        }

        members.Member member = findMember(memberId);
        if (member == null) {
            System.out.println("Return failed: Member ID " + memberId + " was not found.");
            return -1;
        }

        LibraryItem item = findItem(itemId);
        if (item == null) {
            System.out.println("Return failed: Item ID " + itemId + " was not found.");
            return -1;
        }

        if (item.isAvailable()) {
            System.out.println("Return failed: Item ID " + itemId + " is not currently borrowed.");
            return -1;
        }

        if (item.getBorrowerId() != memberId) {
            System.out.println("Return failed: Item ID " + itemId + " is borrowed by member " + item.getBorrowerId() + ", not member " + memberId + ".");
            return -1;
        }

        double fee = daysLate * item.getDailyRate();
        item.returnBy(memberId);
        member.removeBorrowed();
        return fee;
    }

    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("No items are currently stored in the library.");
            return;
        }
        System.out.println("--- Library Items ---");
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getSummary());
        }
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members are currently registered.");
            return;
        }
        System.out.println("--- Registered Members ---");
        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }
}

