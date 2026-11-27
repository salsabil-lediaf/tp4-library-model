 package library.model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

public class ModelTest {

    // Date used in all tests
    private static final LocalDate DAY =
            LocalDate.of(2026, 10, 1);

    // Test 1: Author and Book relationship
    @Test
    public void testAuthorAndBookRelationship() {

        Author author = new Author("Ahmed");
        Book book = new Book("123", "Java", 2026, author);

        assertTrue(book.getAuthors().contains(author));
        assertTrue(author.getBooks().contains(book));
    }

    // Test 2: Copy starts as available
    @Test
    public void testCopyStartsAvailable() {

        Author author = new Author("Ahmed");
        Book book = new Book("123", "Java", 2026, author);

        Copy copy = new Copy("C1", book);

        assertTrue(copy.isAvailable());
        assertEquals(CopyStatus.AVAILABLE, copy.getStatus());
        assertTrue(book.getCopies().contains(copy));
    }

    // Test 3: Borrow registers the loan
    @Test
    public void testBorrowRegistersLoan() {

        Author author = new Author("Ahmed");
        Book book = new Book("123", "Java", 2026, author);
        Copy copy = new Copy("C1", book);

        StudentMember student =
                new StudentMember("S1", "Ali", "ali@email.com", "Master 2");

        Loan loan = student.borrow(copy, DAY);

        assertTrue(student.getLoans().contains(loan));
        assertTrue(copy.getLoans().contains(loan));
        assertEquals(CopyStatus.BORROWED, copy.getStatus());
        assertEquals(loan, copy.getCurrentLoan());
    }

    // Test 4: Student maximum is 5
    @Test
    public void testStudentMaximumLoans() {

        StudentMember student =
                new StudentMember("S1", "Ali", "ali@email.com", "Master 2");

        for (int i = 1; i <= 5; i++) {

            Author author = new Author("Author " + i);
            Book book = new Book("ISBN" + i, "Book " + i, 2026, author);
            Copy copy = new Copy("C" + i, book);

            student.borrow(copy, DAY);
        }

        assertEquals(5, student.getLoans().size());
        assertFalse(student.canBorrow());

        Author author6 = new Author("Author 6");
        Book book6 = new Book("ISBN6", "Book 6", 2026, author6);
        Copy copy6 = new Copy("C6", book6);

        assertThrows(
            IllegalStateException.class,
            () -> student.borrow(copy6, DAY)
        );
    }

    // Test 5: Teacher maximum is 10
    @Test
    public void testTeacherMaximumLoans() {

        TeacherMember teacher =
                new TeacherMember("T1", "Sara", "sara@email.com",
                        "Computer Science");

        for (int i = 1; i <= 10; i++) {

            Author author = new Author("Author " + i);
            Book book = new Book("ISBN" + i, "Book " + i, 2026, author);
            Copy copy = new Copy("C" + i, book);

            teacher.borrow(copy, DAY);
        }

        assertEquals(10, teacher.getLoans().size());
        assertFalse(teacher.canBorrow());
    }

    // Test 6: A copy cannot be borrowed twice
    @Test
    public void testCannotBorrowCopyTwice() {

        Author author = new Author("Ahmed");
        Book book = new Book("123", "Java", 2026, author);
        Copy copy = new Copy("C1", book);

        StudentMember student =
                new StudentMember("S1", "Ali", "ali@email.com", "Master 2");

        student.borrow(copy, DAY);

        assertThrows(
            IllegalStateException.class,
            () -> student.borrow(copy, DAY)
        );
    }

    // Test 7: Closing a loan makes the copy available
    @Test
    public void testCloseLoan() {

        Author author = new Author("Ahmed");
        Book book = new Book("123", "Java", 2026, author);
        Copy copy = new Copy("C1", book);

        StudentMember student =
                new StudentMember("S1", "Ali", "ali@email.com", "Master 2");

        Loan loan = student.borrow(copy, DAY);

        loan.close(DAY.plusDays(5));assertTrue(loan.isClosed());
        assertTrue(copy.isAvailable());
        assertEquals(CopyStatus.AVAILABLE, copy.getStatus());

        // Loan history is preserved
        assertTrue(student.getLoans().contains(loan));
        assertTrue(copy.getLoans().contains(loan));
    }

    // Test 8: Late loan
    @Test
    public void testLateLoan() {

        Author author = new Author("Ahmed");
        Book book = new Book("123", "Java", 2026, author);
        Copy copy = new Copy("C1", book);

        StudentMember student =
                new StudentMember("S1", "Ali", "ali@email.com", "Master 2");

        Loan loan = student.borrow(copy, DAY);

        assertFalse(loan.isLate(DAY.plusDays(14)));
        assertTrue(loan.isLate(DAY.plusDays(15)));
    }

    // Test 9: Collections cannot be modified
    @Test
    public void testUnmodifiableCollections() {

        Author author = new Author("Ahmed");
        Book book = new Book("123", "Java", 2026, author);
        Copy copy = new Copy("C1", book);

        StudentMember student =
                new StudentMember("S1", "Ali", "ali@email.com", "Master 2");

        assertThrows(
            UnsupportedOperationException.class,
            () -> book.getAuthors().add(author)
        );

        assertThrows(
            UnsupportedOperationException.class,
            () -> student.getLoans().add(null)
        );

        assertThrows(
            UnsupportedOperationException.class,
            () -> copy.getLoans().add(null)
        );
    }

    // Test 10: Reservations are ordered by date
    @Test
    public void testReservationOrder() {

        Author author = new Author("Ahmed");
        Book book = new Book("123", "Java", 2026, author);

        StudentMember student1 =
                new StudentMember("S1", "Ali", "ali@email.com", "Master 2");

        StudentMember student2 =
                new StudentMember("S2", "Sara", "sara@email.com", "Licence 3");

        student1.reserve(book, DAY.plusDays(2));
        student2.reserve(book, DAY);

        assertEquals(
            student2,
            book.firstReservation().getMember()
        );
    }

    // Test 11: Only an available copy can be lost
    @Test
    public void testMarkLost() {

        Author author = new Author("Ahmed");
        Book book = new Book("123", "Java", 2026, author);

        Copy copy = new Copy("C1", book);

        // Available copy can be lost
        copy.markLost();

        assertEquals(CopyStatus.LOST, copy.getStatus());
        assertFalse(copy.isAvailable());

        // Borrowed copy cannot be lost
        Book book2 = new Book("456", "Python", 2026, author);
        Copy copy2 = new Copy("C2", book2);

        StudentMember student =
                new StudentMember("S1", "Ali", "ali@email.com", "Master 2");

        student.borrow(copy2, DAY);

        assertThrows(
            IllegalStateException.class,
            () -> copy2.markLost()
        );
    }

    // Test 12: Complete scenario required in Part E
    @Test
    public void testCompletePartEScenario() {

        // 1. Create two authors
        Author author1 = new Author("Ahmed");
        Author author2 = new Author("Sara");

        // 2. Create one book with two authors
        Book book = new Book(
                "978-123",
                "Java Programming",
                2026,
                author1,
                author2
        );

        // 3. Create two copies of the same book
        Copy copy1 = new Copy("C-001", book);
        Copy copy2 = new Copy("C-002", book);

        // 4. Create a student and a teacher
        StudentMember student =
                new StudentMember("S1", "Ali", "ali@email.com", "Master 2");

        TeacherMember teacher =
                new TeacherMember("T1", "Sara", "sara@email.com",
                        "Computer Science");

        // 5. Student borrows both copies
        Loan loan1 = student.borrow(copy1, DAY);
        Loan loan2 = student.borrow(copy2, DAY);// 6. Teacher reserves the book
        LocalDate nextDay = DAY.plusDays(1);
        Reservation reservation = teacher.reserve(book, nextDay);

        // 7. Check authors relationship
        assertTrue(book.getAuthors().contains(author1));
        assertTrue(book.getAuthors().contains(author2));

        assertTrue(author1.getBooks().contains(book));
        assertTrue(author2.getBooks().contains(book));

        // 8. Check copies relationship
        assertTrue(book.getCopies().contains(copy1));
        assertTrue(book.getCopies().contains(copy2));

        assertEquals(book, copy1.getBook());
        assertEquals(book, copy2.getBook());

        // 9. Check student loans
        assertTrue(student.getLoans().contains(loan1));
        assertTrue(student.getLoans().contains(loan2));

        assertTrue(copy1.getLoans().contains(loan1));
        assertTrue(copy2.getLoans().contains(loan2));

        assertEquals(CopyStatus.BORROWED, copy1.getStatus());
        assertEquals(CopyStatus.BORROWED, copy2.getStatus());

        // 10. Check teacher reservation
        assertTrue(teacher.getReservations().contains(reservation));
        assertTrue(book.getReservations().contains(reservation));
        assertEquals(teacher, reservation.getMember());

        // 11. Check student and teacher information
        assertEquals("Master 2", student.getLevel());
        assertEquals("Computer Science", teacher.getDepartment());
    }

    // Test 13: Count available copies
    @Test
    public void testAvailableCopies() {

        Author author = new Author("Ahmed");
        Book book = new Book("123", "Java", 2026, author);

        Copy copy1 = new Copy("C1", book);
        Copy copy2 = new Copy("C2", book);

        // Initially, both copies are available
        assertEquals(2, book.availableCopies());

        StudentMember student =
                new StudentMember("S1", "Ali", "ali@email.com", "Master 2");

        // Borrow one copy
        student.borrow(copy1, DAY);
        assertEquals(1, book.availableCopies());

        // Borrow the second copy
        student.borrow(copy2, DAY);
        assertEquals(0, book.availableCopies());

        // Return one copy
        copy1.getCurrentLoan().close(DAY.plusDays(5));
        assertEquals(1, book.availableCopies());
    }
}