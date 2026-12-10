package P16_Project;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DailyFinePolicy implements FinePolicy {
  private final int dailyFine;
  private long daysLate;

  public DailyFinePolicy(int dailyFine, long daysLate) {
    this.dailyFine = dailyFine;
    this.daysLate = daysLate;
  }

  @Override
  public int calculateFine() {
    if (daysLate <= 0) {
      return 0;
    }

    return (int) (daysLate * dailyFine);
  }
}
