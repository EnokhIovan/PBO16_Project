package P16_Project;

import java.time.LocalDate;

public class Member extends User {
  Member(int id, String name) {
    super(id, name, UserType.MEMBER);
  }
  Member(int id, String name, LocalDate joinDate) {
    super(id, name, UserType.MEMBER, joinDate);
  }
}
