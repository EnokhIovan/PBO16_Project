
package P16_Project;

import java.time.LocalDate;

public class TestLibrary extends Library {

  public TestLibrary(FinePolicyController finePolicyController) {
    super(finePolicyController);

    Admin admin = getAdmin();
    LocalDate today = LocalDate.now();

    // =========================
    // DATA BUKU
    // =========================

    admin.addBook("Clean Code", "Robert C. Martin", "Programming");
    admin.addBook("Atomic Habits", "James Clear", "Self Development");
    admin.addBook("The Pragmatic Programmer", "Andrew Hunt", "Programming");
    admin.addBook("Laskar Pelangi", "Andrea Hirata", "Novel");
    admin.addBook("Rich Dad Poor Dad", "Robert Kiyosaki", "Finance");
    admin.addBook("The Psychology of Money", "Morgan Housel", "Finance");
    admin.addBook("Deep Work", "Cal Newport", "Productivity");
    admin.addBook("Think Again", "Adam Grant", "Psychology");
    admin.addBook("The Alchemist", "Paulo Coelho", "Novel");
    admin.addBook("Start With Why", "Simon Sinek", "Business");
    admin.addBook("Ikigai", "Hector Garcia", "Self Development");

    // =========================
    // DATA MEMBER
    // =========================

    // Member baru
    admin.addMember("Budi", today.minusMonths(6));

    // Member lama
    admin.addMember("Andi", today.minusYears(2));

    // =========================
    // DATA PEMINJAMAN
    // =========================

    // MEMBER BARU

    // 1. Belum jatuh tempo (masih aktif)
    admin.addLoan(1, 1, today.minusDays(3));
    admin.returnBook(1);

    // 2. Dikembalikan tepat pada tanggal jatuh tempo
    admin.addLoan(2, 1, today.minusDays(7));
    admin.returnBook(2);

    // 3. Terlambat 1 hari (Daily)
    admin.addLoan(3, 1, today.minusDays(8));
    admin.returnBook(3);

    // 4. Terlambat 7 hari (Daily)
    admin.addLoan(4, 1, today.minusDays(14));
    admin.returnBook(4);

    // 5. Terlambat 8 hari (Progressive)
    admin.addLoan(5, 1, today.minusDays(15));
    admin.returnBook(5);

    // 6. Terlambat 14 hari (Progressive)
    admin.addLoan(6, 1, today.minusDays(21));
    admin.returnBook(6);

    // 7. Terlambat 15 hari (Progressive)
    admin.addLoan(7, 1, today.minusDays(22));
    admin.returnBook(7);

    // 8. Terlambat 21 hari (Progressive)
    admin.addLoan(8, 1, today.minusDays(28));
    admin.returnBook(8);

    // MEMBER LAMA

    // 9. Dikembalikan tepat pada tanggal jatuh tempo
    admin.addLoan(9, 2, today.minusDays(7));
    admin.returnBook(9);

    // 10. Terlambat 1 hari (Flat)
    admin.addLoan(10, 2, today.minusDays(8));
    admin.returnBook(10);

    // 11. Terlambat 15 hari (Flat)
    admin.addLoan(11, 2, today.minusDays(22));
    admin.returnBook(11);
  }
}
