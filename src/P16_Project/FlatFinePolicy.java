package P16_Project;

import java.time.LocalDate;

public class FlatFinePolicy implements FinePolicy {
  private final int flatFine;
  private long daysLate;

  public FlatFinePolicy(int flatFine, long daysLate) {
    this.flatFine = flatFine;
    this.daysLate = daysLate;
  }

  @Override
  public int calculateFine() {
    return (daysLate > 0) ? flatFine : 0;
  }
}
