package P16_Project;

import java.time.LocalDate;

public abstract class User {
  private int id;
  private String name;
  private UserType type;
  private LocalDate joinDate;

  protected User(int id, String name, UserType type) {
    this(id, name, type, LocalDate.now());
  }
  protected User(int id, String name, UserType type, LocalDate joinDate) {
    this.id = id;
    this.name = name;
    this.type = type;
    this.joinDate = joinDate;
  }

  public int getId() {
    return id;
  }
  public String getName() {
    return name;
  }
  public String getType(boolean labled){
    return getType().getLabelIDN();
  }
  public UserType getType(){
    if(type == UserType.MEMBER && LocalDate.now().isAfter(joinDate.plusYears(1))){
      return UserType.OLD_MEMBER;
    }
    return type;
  }
  public void displayInformation(){
    System.out.printf(
      "(ID: %d)%4s%s | %s%n",
      getId(),"",getName(),getType(true));
  }
}
