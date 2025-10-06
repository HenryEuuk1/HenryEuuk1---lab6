import java.util.Random;

public class TypeB extends Thing {
  private int count = 0;

  public TypeB(int row, int col, int dir, char lab) {
    super(row, col, dir, lab);
  }
  @Override
  public void maybeTurn(Random r) {
    count++;
    if (count == 10) {
      count = 0;
      int i = r.nextInt(3);
      if (i == 0) {
        leftTurn();
      } else if (i == 2) {
        rightTurn();
      }
    }
  }
}
