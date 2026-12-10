package P16_Project;

public abstract class User {
  private int id;
  private String name;
  private String role;

  protected User(int id, String name, String role) {
    this.id = id;
    this.name = name;
    this.role = role;
  }

  public int getId() {
    return id;
  }
  public String getName() {
    return name;
  }
  public String getRole(){
    return role;
  }
  public void displayInformation(){
    System.out.printf(
      "ID\t\t : %d%nNama\t : %s%n",
      getId(), getName());
  }
}