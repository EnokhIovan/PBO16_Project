package P16_Project;

import java.time.LocalDate;

public class FlatFinePolicy implements FinePolicy {
  private final int flatFine;

  public FlatFinePolicy(int flatFine) {
    this.flatFine = flatFine;
  }

  @Override
  public int calculateFine(LocalDate dueDate, LocalDate returnDate) {
    return returnDate.isAfter(dueDate) ? flatFine : 0;
  }
}
