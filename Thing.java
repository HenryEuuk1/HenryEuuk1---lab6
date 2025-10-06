    import java.util.Random;
    abstract class Thing {
    private int row;
    private int col;
    private int dir;
    private char lab;

    Thing(int row, int col, int dir, char lab) {
        this.row = row;
        this.col = col;
        this.dir = dir;
        this.lab = lab;
    }

    public void step() {
    if (dir == 0) {        
        row -= 1;
    } else if (dir == 1) {   
        col += 1;
    } else if (dir == 2) {   
        row += 1;
    } else {                 
        col -= 1;
    }
}


    public void leftTurn() {
        dir = (dir + 3) % 4;
    }
    public void rightTurn() {
        dir = (dir + 1) % 4;
    }
    public abstract void maybeTurn(Random r);
    public int getRow() {
        return row;
    }
    public int getCol() {
        return col;
    }
    public int getDir() {
        return dir;
    }
    public char getLab() {
        return lab;
    }
    @Override
    public String toString() {
        return row + " " + col + " " + lab;
    }
}
