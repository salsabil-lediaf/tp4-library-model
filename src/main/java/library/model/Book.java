 package library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Book {

    private String isbn;
    private String title;
    private int publicationYear;

    private List<Author> authors;
    private List<Copy> copies;
    private List<Reservation> reservations;

    // Constructor
    public Book(String isbn, String title, int publicationYear,
                Author... authors) {

        if (authors == null || authors.length == 0) {
            throw new IllegalArgumentException(
                "A book must have at least one author"
            );
        }

        this.isbn = isbn;
        this.title = title;
        this.publicationYear = publicationYear;

        this.authors = new ArrayList<>();
        this.copies = new ArrayList<>();
        this.reservations = new ArrayList<>();

        for (Author author : authors) {
            addAuthor(author);
        }
    }

    // Getters
    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public List<Author> getAuthors() {
        return Collections.unmodifiableList(authors);
    }

    public List<Copy> getCopies() {
        return Collections.unmodifiableList(copies);
    }

    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    // Add an author and update both sides
    public void addAuthor(Author author) {

        if (author == null) {
            throw new IllegalArgumentException(
                "Author cannot be null"
            );
        }

        if (!authors.contains(author)) {
            authors.add(author);
            author.addBook(this);
        }
    }

    // Add a copy
    void addCopy(Copy copy) {

        if (copy != null && !copies.contains(copy)) {
            copies.add(copy);
        }
    }

    // Add a reservation
    void addReservation(Reservation reservation) {

        if (reservation != null &&
            !reservations.contains(reservation)) {

            reservations.add(reservation);

            reservations.sort((r1, r2) ->
                r1.getReservationDate().compareTo(
                    r2.getReservationDate()
                )
            );
        }
    }

    // Return the oldest reservation
    public Reservation firstReservation() {

        if (reservations.isEmpty()) {
            return null;
        }

        return reservations.get(0);
    }

    // Count the available copies of this book
    public int availableCopies() {

        int count = 0;

        for (Copy copy : copies) {
            if (copy.isAvailable()) {
                count++;
            }
        }

        return count;
    }
}