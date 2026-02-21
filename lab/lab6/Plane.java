import java.util.Arrays;

public class Plane {
  private PlaneSeat[] seat;
  private int numEmptySeat;

  public Plane() {
    seat = new PlaneSeat[12];
    for (int i = 0; i < seat.length; i++) {
      seat[i] = new PlaneSeat(i + 1); // seatId 1..12
    }
    numEmptySeat = seat.length;
  }

  // Return a sorted COPY by ascending customerID (occupied seats first),
  // leaving original array untouched.
  private PlaneSeat[] sortSeats() {
    PlaneSeat[] copy = Arrays.copyOf(seat, seat.length);

    // simple bubble sort per lab style (fine for 12 items)
    for (int i = 0; i < copy.length - 1; i++) {
      for (int j = 0; j < copy.length - 1 - i; j++) {
        int a = copy[j].isOccupied() ? copy[j].getCustomerID() : Integer.MAX_VALUE;
        int b = copy[j + 1].isOccupied() ? copy[j + 1].getCustomerID() : Integer.MAX_VALUE;
        if (a > b) {
          PlaneSeat tmp = copy[j];
          copy[j] = copy[j + 1];
          copy[j + 1] = tmp;
        }
      }
    }
    return copy;
  }

  public void showNumEmptySeats() {
    System.out.println("There are " + numEmptySeat + " empty seats");
  }

  public void showEmptySeats() {
    System.out.println("The following seats are empty:");
    for (PlaneSeat ps : seat) {
      if (!ps.isOccupied()) {
        System.out.println("SeatID " + ps.getSeatID());
      }
    }
  }

  public void showAssignedSeats(boolean bySeatId) {
    System.out.println("The seat assignments are as follow:");

    if (bySeatId) {
      for (PlaneSeat ps : seat) {
        if (ps.isOccupied()) {
          System.out.println("SeatID " + ps.getSeatID() +
              " assigned to CustomerID " + ps.getCustomerID() + ".");
        }
      }
    } else {
      PlaneSeat[] sorted = sortSeats();
      for (PlaneSeat ps : sorted) {
        if (ps.isOccupied()) {
          System.out.println("SeatID " + ps.getSeatID() +
              " assigned to CustomerID " + ps.getCustomerID() + ".");
        }
      }
    }
  }

  public void assignSeat(int seatId, int cust_id) {
    // validate seatId
    if (seatId < 1 || seatId > seat.length) {
      System.out.println("Invalid SeatID.");
      return;
    }

    PlaneSeat target = seat[seatId - 1];

    if (target.isOccupied()) {
      System.out.println("Seat already assigned to a customer.");
      return;
    }

    // optional safety: prevent duplicate customer IDs across seats
    for (PlaneSeat ps : seat) {
      if (ps.isOccupied() && ps.getCustomerID() == cust_id) {
        System.out.println("Customer already has a seat assigned.");
        return;
      }
    }

    target.assign(cust_id);
    numEmptySeat--;
    System.out.println("Seat Assigned!");
  }

  public void unAssignSeat(int seatId) {
    if (seatId < 1 || seatId > seat.length) {
      System.out.println("Invalid SeatID.");
      return;
    }

    PlaneSeat target = seat[seatId - 1];

    if (!target.isOccupied()) {
      System.out.println("Seat is already empty.");
      return;
    }

    target.unAssign();
    numEmptySeat++;
    System.out.println("Seat Unassigned!");
  }
}
