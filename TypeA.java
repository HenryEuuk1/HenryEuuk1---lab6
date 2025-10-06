import java.util.Random;

public class TypeA extends Thing {
        public TypeA(int row, int col, int dir, char lab) {
        super(row, col, dir, lab);
    }

    @Override
    public void maybeTurn(Random r) {
        int i = r.nextInt(3);
        if (i == 0) {
            leftTurn();
        } else if (i == 2) {
            rightTurn();
        }
    }
}
