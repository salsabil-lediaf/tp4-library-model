 package library.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Member {

    // Informations du membre
    private String memberId;
    private String name;
    private String email;

    // Historique des emprunts
    private List<Loan> loans;

    // Historique des reservations
    private List<Reservation> reservations;

    // Constructeur
    public Member(String memberId, String name, String email) {

        this.memberId = memberId;
        this.name = name;
        this.email = email;

        this.loans = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    // Getters
    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<Loan> getLoans() {
        return Collections.unmodifiableList(loans);
    }

    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    // Chaque type de membre possède sa propre limite
    public abstract int getMaxLoans();

    // Vérifier si le membre peut emprunter
    public boolean canBorrow() {
        int activeLoans = 0;

        for (Loan loan : loans) {
            if (!loan.isClosed()) {
                activeLoans++;
            }
        }

        return activeLoans < getMaxLoans();
    }

    // Emprunter une copie
    public Loan borrow(Copy copy, LocalDate startDate) {

        if (copy == null || !copy.isAvailable()) {
            throw new IllegalStateException(
                "Copy is not available"
            );
        }

        if (!canBorrow()) {
            throw new IllegalStateException(
                "Maximum number of loans reached"
            );
        }

        return new Loan(this, copy, startDate);
    }

    // Réserver un livre
    public Reservation reserve(Book book, LocalDate date) {

        if (book == null) {
            throw new IllegalArgumentException(
                "Book cannot be null"
            );
        }

        return new Reservation(this, book, date);
    }

    // Enregistrer un emprunt
    void addLoan(Loan loan) {
        if (loan != null && !loans.contains(loan)) {
            loans.add(loan);
        }
    }

    // Enregistrer une réservation
    void addReservation(Reservation reservation) {
        if (reservation != null &&
            !reservations.contains(reservation)) {
            reservations.add(reservation);
        }
    }
}