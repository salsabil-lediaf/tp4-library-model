 package library.model;

// Teacher member: maximum 10 active loans
public class TeacherMember extends Member {

    private String department;

    // Constructor
    public TeacherMember(String memberId, String name, String email,
                         String department) {
        super(memberId, name, email);
        this.department = department;
    }

    // Getter
    public String getDepartment() {
        return department;
    }

    @Override
    public int getMaxLoans() {
        return 10;
    }
}