package P16_Project;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {
  static final int LOAN_DURATION_DAYS = 7;

  private int id;
  private Book book;
  private Admin admin;
  private Member member;
  private LocalDate borrowDate;
  private LocalDate dueDate;
  private LocalDate returnDate;
  private boolean isReturned;
  private int fine;
  private FinePolicyController finePolicyController;

  Loan(int id, Book book, Admin admin, Member member, LocalDate borrowDate, FinePolicyController finePolicyController) {
    this.id = id;
    this.book = book;
    this.admin = admin;
    this.member = member;
    this.borrowDate = borrowDate;
    this.dueDate = borrowDate.plusDays(LOAN_DURATION_DAYS);
    this.returnDate = null;
    this.isReturned = false;
    this.finePolicyController = finePolicyController;
    this.book.markBorrowed();
  }

  // Tidak Menerima custom date
  void returnBook() {
    returnBook(LocalDate.now());
  }
  // Menerima custom date
  void returnBook(LocalDate returnDate) {
    if (isReturned) {
      return;
    }

    long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
    this.isReturned = true;
    this.returnDate = returnDate;
    this.fine = finePolicyController.getPolicy(member, daysLate).calculateFine();
    this.book.markReturned();
  }
  public Book getBook() {
    return book;
  }
  public Member getMember() {
    return member;
  }
  public int getFine() {
    return fine;
  }
  public boolean isReturned() {
    return isReturned;
  }

  public void displayLoan() {
    System.out.println("ID Pinjam     : " + id);
    System.out.println("Buku          : " + book.getTitle() + " (ID " + book.getId() + ")");
    System.out.println("Admin         : " + admin.getName() + " (ID " + admin.getId() + ")");
    System.out.println("Member        : " + member.getName() + " (ID " + member.getId() + ")");
    System.out.println("Tgl Pinjam    : " + borrowDate);
    System.out.println("Jatuh Tempo   : " + dueDate);
    System.out.println("Tgl Kembali   : " + (returnDate != null ? returnDate : "-"));
    System.out.println("Sudah Kembali : " + (isReturned ? "Ya" : "Belum"));
    System.out.println("Denda         : Rp" + fine);
  }
}
