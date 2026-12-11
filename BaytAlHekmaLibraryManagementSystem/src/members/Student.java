package members;

public class Student extends Member {
    private static final String TYPE_NAME = "Student";
    private static final int MAX_BORROW_LIMIT = 3;

    private int grade;

    public Student(int id, String name, int grade) {
        super(id, name, TYPE_NAME, MAX_BORROW_LIMIT);
        if (grade < 1 || grade > 12) {
            throw new IllegalArgumentException("Grade must be between 1 and 12.");
        }
        this.grade = grade;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }
}
