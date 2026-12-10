package P16_Project;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ProgressiveFinePolicy implements FinePolicy {
  private final int initialFine;
  private final double reductionRatio;
  private long daysLate;

  public ProgressiveFinePolicy(int initialFine, double reductionRatio, long daysLate) {
    this.initialFine = initialFine;
    this.reductionRatio = 1.0 - (reductionRatio % 100) / 100.0;
    this.daysLate = daysLate;
  }

  @Override
  public int calculateFine() {

    if (daysLate <= 7) {
      return 0;
    }

    long remainingDays = daysLate - 7;
    double currentFine = initialFine;
    double totalFine = 0;

    while (remainingDays > 0) {
      currentFine *= reductionRatio;

      long periodDays = Math.min(remainingDays, 7);

      totalFine += periodDays * currentFine;
      remainingDays -= periodDays;
    }

    return (int) Math.round(totalFine);
  }
}