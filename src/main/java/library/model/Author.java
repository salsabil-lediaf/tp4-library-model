 package library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Author {

    // Informations de l'auteur
    private String name;

    // Liste des livres écrits par cet auteur
    private List<Book> books;

    // Constructeur
    public Author(String name) {
        this.name = name;
        this.books = new ArrayList<>();
    }

    // Retourner le nom de l'auteur
    public String getName() {
        return name;
    }

    // Retourner les livres sans permettre leur modification directe
    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    // Ajouter un livre à la liste de l'auteur
    // Package-private : pas de public
    void addBook(Book book) {
        if (book != null && !books.contains(book)) {
            books.add(book);
        }
    }
}
