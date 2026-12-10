package P16_Project;

public class FinePolicyController {
  public FinePolicy getPolicy(User member, int fine, double reductionRatio, long daysLate) {
    return switch (member.getType()) {
      case MEMBER -> {
        if (daysLate > 7) {
          yield new ProgressiveFinePolicy(fine, reductionRatio);
        }

        yield new DailyFinePolicy(fine);
      }

      case OLD_MEMBER -> new FlatFinePolicy(fine);
    };
  }
}