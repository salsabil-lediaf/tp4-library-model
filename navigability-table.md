# Navigability Table

| Association | Direction(s) | Needed by |
|---|---|---|
| Book - Author | Bidirectional | Book.addAuthor(), getAuthors(), Author.getBooks() |
| Book - Copy | Bidirectional | Creating a copy, counting available copies |
| Member - Loan | Bidirectional | Member.borrow(), accessing member loan history |
| Copy - Loan | Bidirectional | Checking current loan and copy availability |
| Member - Reservation | Bidirectional | Member.reserve(), accessing reservation history |
| Book - Reservation | Bidirectional | Book.firstReservation(), accessing reservations |