 package library.model;

import java.time.LocalDate;

public class Reservation {

    // Member who made the reservation
    private Member member;

    // Book being reserved
    private Book book;

    // Date of reservation
    public LocalDate reservationDate;

    // Constructor: package-private
    Reservation(Member member, Book book, LocalDate reservationDate) {

        if (member == null || book == null || reservationDate == null) {
            throw new IllegalArgumentException(
                "Member, Book and date cannot be null"
            );
        }

        this.member = member;
        this.book = book;
        this.reservationDate = reservationDate;

        // Register reservation in both objects
        member.addReservation(this);
        book.addReservation(this);
    }

    public Member getMember() {
        return member;
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }
}