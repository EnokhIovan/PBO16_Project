package P16_Project;

public enum UserType {
  ADMIN,
  MEMBER,
  OLD_MEMBER;

  public String getLabelIDN(){
    return switch (this){
      case ADMIN -> "admin";
      case MEMBER -> "anggota";
      case OLD_MEMBER -> "anggota_lama";
    };
  }
}
