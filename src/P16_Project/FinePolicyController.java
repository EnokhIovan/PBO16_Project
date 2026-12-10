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
      case MEMBER -> {
        if (daysLate > 7) {
          yield new ProgressiveFinePolicy(this.fine, this.reductionRatio, daysLate);
        }

        yield new DailyFinePolicy(this.fine, daysLate);
      }

      case OLD_MEMBER -> new FlatFinePolicy(this.fine, daysLate);
      case ADMIN -> throw new IllegalArgumentException("Admin tidak memiliki kebijakan denda.");
    };
  }
}