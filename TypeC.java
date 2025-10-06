import java.util.Random;

public class TypeC extends Thing {
  private boolean left = true;

  public TypeC(int row, int col, int dir, char lab) {
    super(row, col, dir, lab);
  }

  @Override
  public void maybeTurn(Random r) {
    if (left) {
      leftTurn();
    } else {
      rightTurn();
    }
    left = !left;
  }
}
