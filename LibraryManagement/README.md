## Library Management
* Build a library management system that allows members to borrow & return books, manage book inventory, track loans & catalog search

### Requirements
* Book Management: The system manages a catalog of books, each with multiple copies.
* Member Management: The system manages library members who can borrow and return books.
* Loan Management: The system tracks which member has borrowed which book copy and when.
* Borrowing and Returning: Members can borrow available book copies and return them.
* Catalog Search: Members can search for books by title, author, or ISBN.

### Entities
* Member
  * id
  * name
  * getId()
* Book
  * id
  * name
  * author
  * ISBN
* BookCopy
  * id
  * bookId
  * status
* Loan
  * id
  * bookId
  * copyId
  * memberId
  * takenOn
  * returnedOn
* BookService
  * instance
  * List<Book> books
  * Map<Author, List<BookIds>>authorSearch
  * Map<Name, Book>bookSearch
  * Map<ISBN, Book>isbnSearch
  * Map<loadId, Loan>borrows