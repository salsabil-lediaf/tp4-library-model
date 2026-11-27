 package library.model;

import java.time.LocalDate;

public class Loan {

    // Informations about the loan
    private Member member;
    private Copy copy;

    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    // Constructor: package-private
    Loan(Member member, Copy copy, LocalDate startDate) {

        if (member == null || copy == null || startDate == null) {
            throw new IllegalArgumentException(
                "Member, Copy and startDate cannot be null"
            );
        }

        this.member = member;
        this.copy = copy;
        this.startDate = startDate;

        // The loan duration is 14 days
        this.dueDate = startDate.plusDays(14);

        this.returnDate = null;

        // Register the loan in both objects
        member.addLoan(this);
        copy.addLoan(this);
    }

    public Member getMember() {
        return member;
    }

    public Copy getCopy() {
        return copy;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    // Check if the loan is closed
    public boolean isClosed() {
        return returnDate != null;
    }

    // Close the loan when the book is returned
    public void close(LocalDate returnDate) {

        if (returnDate == null) {
            throw new IllegalArgumentException(
                "Return date cannot be null"
            );
        }

        if (isClosed()) {
            throw new IllegalStateException(
                "This loan is already closed"
            );
        }

        this.returnDate = returnDate;

        // Make the copy available again
        copy.makeAvailable();
    }

    // Check if the loan is late
    public boolean isLate(LocalDate today) {

        if (today == null) {
            throw new IllegalArgumentException(
                "Today cannot be null"
            );
        }

        LocalDate checkDate = isClosed()
            ? returnDate
            : today;

        return checkDate.isAfter(dueDate);
    }
}
