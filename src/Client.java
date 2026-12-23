public class Client {
    public static void main(String[] args) {
        Player playerX = new Player(Symbol.X, "Player X");
        Player playerO = new Player(Symbol.O, "Player O");
        Game game = new Game(playerX, playerO, 3);

        // Hardcoded moves as {row, col}. X completes the main diagonal on the 5th move.
        int[][] moves = {
                {0, 0}, // X
                {0, 1}, // O
                {1, 1}, // X
                {0, 2}, // O
                {2, 2}  // X -> diagonal win
        };

        System.out.println("Starting Tic-Tac-Toe simulation");
        game.printBoard();

        for (int i = 0; i < moves.length; i++) {
            int row = moves[i][0];
            int col = moves[i][1];
            System.out.println("Move " + (i + 1) + ": (" + row + ", " + col + ")");
            game.makeMove(row, col);
            game.printBoard();

            if (game.getGameStatus() != GameStatus.INPROGRESS) {
                break;
            }
        }
        System.out.println("Final result: " + game.getGameStatus());
    }
}
