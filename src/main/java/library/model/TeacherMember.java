 package library.model;

// Teacher member: maximum 10 active loans
public class TeacherMember extends Member {

    public TeacherMember(String memberId, String name, String email) {
        super(memberId, name, email);
    }

    @Override
    public int getMaxLoans() {
        return 10;
    }
}
