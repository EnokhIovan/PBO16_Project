package P16_Project;

import java.util.List;
import java.util.Scanner;

public class Main {
  private final Scanner input = new Scanner(System.in);
  private final Library library;
  private final Admin admin;
  private record MenuItem(String label, Runnable action) {}
  private final List<MenuItem> menus = List.of(
    new MenuItem("Tambah Anggota", this::addMember),
    new MenuItem("Tambah Buku", this::addBook),
    new MenuItem("Tambah Peminjaman", this::addLoan),
    new MenuItem("Kembalikan Buku", this::returnBook),
    new MenuItem("Lihat Anggota", this::showMembers),
    new MenuItem("Lihat Buku", this::showBooks),
    new MenuItem("Lihat Peminjaman", this::showLoans),
    new MenuItem("Keluar", () -> {
      System.out.println(">> Aplikasi ditutup, terima kasih! <<");
      System.exit(1);
    })
  );

  public Main() {
//    library = new Library(new FinePolicyController(3000, 20));
    library = new TestLibrary(new FinePolicyController(5000, 40));
    library.getMembers().add(
      100, new Member(101, "Hardiyanto"));
    admin = library.getAdmin();
  }

  private void menu() {
    while (true) {
      System.out.println("\n-=-=-=-=- Sistem Pengelolaan Perpustakaan -=-=-=-=-");
      for (int i = 0; i < menus.size(); i++) {
        System.out.println((i + 1) + ". " + menus.get(i).label());
      }

      System.out.print("Pilih menu: ");
      int choice = input.nextInt();
      input.nextLine();

      if (choice < 1 || choice > menus.size()) {
        System.out.println(">> Pilihan tidak valid!");
        continue;
      }
      menus.get(choice - 1).action().run();
    }
  }

  private void addMember() {
    System.out.println("\n=== Tambah Anggota ===");
    System.out.print("Nama\t: ");
    admin.addMember(input.nextLine());
    System.out.println();
  }
  private void addBook() {
    System.out.println("\n=== Tambah Buku ===");
    while(true){
      System.out.print("Judul\t: ");
      String title = input.nextLine();
      System.out.print("Penulis\t: ");
      String author = input.nextLine();
      System.out.print("Kategori: ");
      String category= input.nextLine();
      admin.addBook(title, author, category);

      System.out.print(">> Ingin membuat lagi [y/t]?");
      if(!input.nextLine().equalsIgnoreCase("y")){break;}
    }
  }
  private void addLoan() {
    System.out.println("\n=== Tambah Peminjaman ===");
    while(true){
      System.out.print("ID Buku\t\t: ");
      int bookId = input.nextInt();
      System.out.print("ID Anggota\t: ");
      int memberID = input.nextInt();
      input.nextLine();
      admin.addLoan(bookId, memberID);

      System.out.print(">> Ingin membuat lagi [y/t]?");
      if(!input.nextLine().equalsIgnoreCase("y")){break;}
    }
  }
  private void returnBook() {
    System.out.println("\n=== Pengembalian Buku ===");
    System.out.print("ID Buku\t\t: ");
    admin.returnBook(input.nextInt());
    System.out.println();
  }
  private void showMembers() {
    library.displayMembers();
  }
  private void showBooks() {
    library.displayBooks();
  }
  private void showLoans() {
    library.displayLoans();
  }

  public static void main(String[] args) {
    new Main().menu();
  }
}
