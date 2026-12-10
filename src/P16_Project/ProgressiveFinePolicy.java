package P16_Project;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ProgressiveFinePolicy implements FinePolicy {
  private final int initialFine;
  private final double reductionRatio;

  public ProgressiveFinePolicy(int initialFine, double reductionRatio) {
    this.initialFine = initialFine;
    this.reductionRatio = reductionRatio;
  }

  @Override
  public int calculateFine(LocalDate dueDate, LocalDate returnDate) {
    long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);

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