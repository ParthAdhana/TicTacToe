public class Game {
    private GameStatus gameStatus;
    private Board board;
    private Player[] players;
    private int playerIndex;

    Game(Player player1, Player player2 , int boardSize)
    {
        this.board=new Board(boardSize);
        this.players = new Player[] {player1,player2};
        this.gameStatus=GameStatus.INPROGRESS;
        this.playerIndex=0;
    }

    public void makeMove(int row, int col)
    {
        // check if game is still in progress
        if(gameStatus!=GameStatus.INPROGRESS)
        {
            throw new RuntimeException("Invalid Move ,Game already completed");
        }
        if(!board.inBounds(row, col))
        {
            throw new RuntimeException("Invalid move: (" + row + ", " + col + ") is outside the board");
        }
        if(!board.isValidMove( row, col))
        {
            throw new RuntimeException("Cell (" + row + ", " + col + ") is already filled");
        }
        Player currPlayer= players[playerIndex];
        board.makeMove(row,col,currPlayer.getSymbol());

        //check for win
        if(board.checkForWin(row,col,currPlayer.getSymbol()))
        {
            gameStatus=currPlayer.getSymbol()==Symbol.X?GameStatus.WINNER_X:GameStatus.WINNER_O;
            System.out.println("GAME COMPLETED ");
            return;
        }

        // check for draw
        if(board.isFull())
        {
            System.out.println("Board is Full");
            gameStatus=GameStatus.DRAW;
            return;
        }
        playerIndex=playerIndex^1;
    }

    public GameStatus getGameStatus()
    {
        return gameStatus;
    }

    public void printBoard()
    {
        board.print();
    }

}
