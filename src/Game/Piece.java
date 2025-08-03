package Game;

public abstract class Piece {
    private boolean isWhite = true;
    private boolean isDead = false;
    public Piece(boolean iswhite) {
        this.isWhite = iswhite;
    }
    public boolean isWhite() {
        return isWhite;
    }
    public boolean isDead() {
        return isDead;
    }
    public void setDead(boolean isDead) {
        this.isDead = isDead;
    }
    public void setWhite(boolean isWhite) {
        this.isWhite = isWhite;
    }

    public String print() {
        return " X ";
    }

    public abstract boolean canMove(Board board, Spot start, Spot end) throws Exception;
}
