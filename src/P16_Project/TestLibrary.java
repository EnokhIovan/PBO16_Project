
package P16_Project;

import java.time.LocalDate;

public class TestLibrary extends Library {

  public TestLibrary(FinePolicyController finePolicyController) {
    super(finePolicyController);

    Admin admin = getAdmin();

    // Data buku
    admin.addBook("Clean Code", "Robert C. Martin", "Programming");
    admin.addBook("Atomic Habits", "James Clear", "Self Development");
    admin.addBook("The Pragmatic Programmer", "Andrew Hunt", "Programming");
    admin.addBook("Laskar Pelangi", "Andrea Hirata", "Novel");

    // Data member
    admin.addMember("Budi");
    admin.addMember("Andi", LocalDate.now().minusYears(2));
    admin.addMember("Citra");

    // Data peminjaman
    admin.addLoan(1, 1, LocalDate.now().minusDays(15));
    admin.addLoan(2, 2, LocalDate.now().minusDays(5));
    admin.addLoan(3, 3, LocalDate.now().minusDays(10));
  }
}
