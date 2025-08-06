package Game.Players;

public class HumanPlayer extends Player {
    public HumanPlayer(boolean whiteSide)
    {
        this.whiteSide = whiteSide;
        this.humanPlayer = true;
    }
    public void print() {
        if (whiteSide) {
            System.out.println("White: Human Player");
        } else {
            System.out.println("Black: Human Player");
        }
    }
}
