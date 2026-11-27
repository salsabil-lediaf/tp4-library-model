 package library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Copy {

    // Identifiant unique de la copie
    private String copyId;

    // Le livre auquel appartient cette copie
    private Book book;

    // Etat actuel de la copie
    private CopyStatus status;

    // Historique des emprunts
    private List<Loan> loans;

    // Constructeur
    public Copy(String copyId, Book book) {

        if (book == null) {
            throw new IllegalArgumentException(
                "Book cannot be null"
            );
        }

        this.copyId = copyId;
        this.book = book;
        this.status = CopyStatus.AVAILABLE;

        this.loans = new ArrayList<>();

        // Enregistrer cette copie dans le livre
        book.addCopy(this);
    }

    // Retourner l'identifiant
    public String getCopyId() {
        return copyId;
    }

    // Retourner le livre
    public Book getBook() {
        return book;
    }

    // Retourner l'etat
    public CopyStatus getStatus() {
        return status;
    }

    // Retourner l'historique des emprunts
    public List<Loan> getLoans() {
        return Collections.unmodifiableList(loans);
    }

    // Verifier si la copie est disponible
    public boolean isAvailable() {
        return status == CopyStatus.AVAILABLE;
    }

    // Ajouter un emprunt a l'historique
    void addLoan(Loan loan) {
        if (loan != null && !loans.contains(loan)) {
            loans.add(loan);
            status = CopyStatus.BORROWED;
        }
    }

    // Retourner l'emprunt en cours
    public Loan getCurrentLoan() {

        for (Loan loan : loans) {

            if (!loan.isClosed()) {
                return loan;
            }
        }

        return null;
    }

    // Rendre la copie disponible
    void makeAvailable() {
        if (status == CopyStatus.BORROWED) {
            status = CopyStatus.AVAILABLE;
        }
    }

    // Marquer la copie comme perdue
    public void markLost() {

        if (!isAvailable()) {
            throw new IllegalStateException(
                "Only an available copy can be marked as lost"
            );
        }

        status = CopyStatus.LOST;
    }
}
