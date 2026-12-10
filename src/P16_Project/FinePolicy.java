package P16_Project;

import java.time.LocalDate;

public interface FinePolicy {
  int calculateFine(LocalDate dueDate, LocalDate returnDate);
}
