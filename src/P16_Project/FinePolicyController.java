package P16_Project;

public class FinePolicyController {
  private int fine;
  private double reductionRatio;

  public FinePolicyController(int fine, double reductionRatio){
    this.fine = fine;
    this.reductionRatio = reductionRatio;
  }


  public FinePolicy getPolicy(User member, long daysLate) {
    return switch (member.getType()) {
      case MEMBER -> new WeeklyFinePolicy(
        this.fine,
        this.reductionRatio,
        daysLate
      );

      case OLD_MEMBER -> new FlatFinePolicy(this.fine, daysLate);

      default -> throw new IllegalArgumentException(
        "Admin tidak memiliki kebijakan denda."
      );
    };
  }

}