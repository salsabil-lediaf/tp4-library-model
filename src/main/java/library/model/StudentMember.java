 package library.model;

// Student member: maximum 5 active loans
public class StudentMember extends Member {

    public StudentMember(String memberId, String name, String email) {
        super(memberId, name, email);
    }

    @Override
    public int getMaxLoans() {
        return 5;
    }
}
