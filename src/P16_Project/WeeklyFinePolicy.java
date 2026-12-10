
package P16_Project;

public class WeeklyFinePolicy implements FinePolicy {
  private final int initialFine;
  private final double reductionRatio;
  private final long daysLate;

  public WeeklyFinePolicy(int initialFine, double reductionRatio, long daysLate) {
    this.initialFine = initialFine;
    this.reductionRatio = 1.0 - (reductionRatio % 100) / 100.0;
    this.daysLate = daysLate;
  }

  @Override
  public int calculateFine() {
    if (daysLate <= 0) {
      return 0;
    }

    long remainingDays = daysLate;
    double currentFine = initialFine;
    double totalFine = 0;

    while (remainingDays > 0) {
      long periodDays = Math.min(remainingDays, 7);

      totalFine += periodDays * currentFine;
      remainingDays -= periodDays;

      currentFine *= reductionRatio;
    }

    return (int) Math.round(totalFine);
  }
}
