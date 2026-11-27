 package library.model;

// Student member: maximum 5 active loans
public class StudentMember extends Member {

    private String level;

    // Constructor
    public StudentMember(String memberId, String name, String email,
                         String level) {
        super(memberId, name, email);
        this.level = level;
    }

    // Getter
    public String getLevel() {
        return level;
    }

    @Override
    public int getMaxLoans() {
        return 5;
    }
}