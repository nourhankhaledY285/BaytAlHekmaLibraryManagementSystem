package members;

public class Teacher extends Member {
    private static final String TYPE_NAME = "Teacher";
    private static final int MAX_BORROW_LIMIT = 5;

    private String department;

    public Teacher(int id, String name, String department) {
        super(id, name, TYPE_NAME, MAX_BORROW_LIMIT);
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department cannot be blank.");
        }
        this.department = department.trim();
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String getExtraDetail() {
        return "Department: " + department;
    }
}

