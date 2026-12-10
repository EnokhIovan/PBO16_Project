package P16_Project;

import java.time.LocalDate;

public class Admin extends User {
  private Library library;

  public Admin(int id, String name, Library library) {
    super(id, name, UserType.ADMIN);
    this.library = library;
  }

  public Book addBook(String title, String author, String category) {
    int bookId = library.getBooks().size() + 1;
    Book book = new Book(bookId, title, author, category);
    library.saveBook(book);
    return book;
  }

  public Member addMember(String name) {
    return addMember(name, LocalDate.now());
  }
  public Member addMember(String name, LocalDate joinDate) {
    int memberId = library.getMembers().size() + 1;
    Member member = new Member(memberId, name, joinDate);
    library.saveMember(member);
    return member;
  }

  // Tidak menerima custom date
  public void addLoan(int bookId, int memberId) {
    addLoan(bookId, memberId, LocalDate.now());
  }
  // Menerima custom date
  public void addLoan(int bookId, int memberId, LocalDate borrowDate) {
    Book book = library.findBookById(bookId);
    if (book == null) {
      System.out.println(">> Buku dengan ID " + bookId + " tidak ditemukan.");
      return;
    }

    Member member = library.findMemberById(memberId);
    if (member == null) {
      System.out.println(">> Member dengan ID " + memberId + " tidak ditemukan.");
      return;
    }

    if (!book.isAvailable()) {
      System.out.println(">> Buku '" + book.getTitle() + "' sedang dipinjam.");
      return;
    }

    int loanId = library.getLoans().size() + 1;
    Loan loan = new Loan(loanId, book, this, member, borrowDate, library.getFinePolicyController());
    library.saveLoan(loan);

    System.out.println(">> Buku '" + book.getTitle() + "' berhasil dipinjam oleh "
      + member.getName() + ".");
  }
  
  public void returnBook(int bookId) {
    Book book = library.findBookById(bookId);
    if (book == null) {
      System.out.println(">> Buku dengan ID " + bookId + " tidak ditemukan.");
      return;
    }

    Loan loan = library.findActiveLoanByBookId(bookId);
    if (loan == null) {
      System.out.println(">> Buku '" + book.getTitle() + "' tidak sedang dipinjam.");
      return;
    }

    loan.returnBook();
    String message = ">> Buku '" + book.getTitle() + "' berhasil dikembalikan oleh "
      + loan.getMember().getName() + ".";
    if (loan.getFine() > 0) {
      message += " Denda keterlambatan: Rp" + loan.getFine();
    }
    System.out.println(message);
  }
}