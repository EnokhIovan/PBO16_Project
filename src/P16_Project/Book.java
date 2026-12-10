package P16_Project;

public class Book {
  private int id;
  private String title;
  private String author;
  private String category;
  private boolean isAvailable;

  Book(int id, String title, String author, String category) {
    this.id = id;
    this.title = title;
    this.author = author;
    this.category = category;
    this.isAvailable = true;
  }

  public int getId() {
    return id;
  }
  public String getTitle() {
    return title;
  }
  public boolean isAvailable() {
    return isAvailable;
  }
  void markBorrowed() {
    this.isAvailable = false;
  }
  void markReturned() {
    this.isAvailable = true;
  }
  public void bookDisplay() {
    System.out.printf(
      "(ID: %d)%3s%s | Pnls: %s | Ktgr: %s | %s%n",
      id,"",title, author, category, (isAvailable ? "Tersedia" : "Tidak Tersedia"));
  }
}
