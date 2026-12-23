public class Board {
    private Cell[][] cells;
    private final int size;
    Board(int size)
    {
        if(size<=0)
        {
            throw new IllegalArgumentException("Board size must be positive, got " + size);
        }
        this.size=size;
        this.cells= new Cell[size][size];
        for(int row=0; row<size; row++)
        {
            for(int col=0; col<size; col++)
            {
                cells[row][col]=new Cell();
            }
        }
    }
    public boolean inBounds(int row, int col)
    {
        return row>=0 && row<size && col>=0 && col<size;
    }
    public boolean isValidMove(int row, int col)
    {
        if(inBounds(row,col)) {
            return cells[row][col].isEmpty();
        }
        return false;
    }
    public boolean makeMove(int row, int col, Symbol symbol)
    {
        if(isValidMove(row,col))
        {
            cells[row][col].mark(symbol);
            return true;
        }
        System.out.println("Invalid Move try again");
        return false;
    }
    public boolean isFull()
    {
        for(int row=0; row< size; row++)
        {
            for(int col=0; col< size; col++)
            {
                if(cells[row][col].isEmpty())return false;
            }
        }
        return true;
    }

    // Counts consecutive cells holding `symbol` starting next to (row,col) and moving by (dRow,dCol)
    private int countInDirection(int row, int col, int dRow, int dCol, Symbol symbol)
    {
        int count=0;
        int r=row+dRow;
        int c=col+dCol;
        while(inBounds(r,c) && cells[r][c].getSymbol()==symbol)
        {
            count++;
            r+=dRow;
            c+=dCol;
        }
        return count;
    }

    // Checks horizontal, vertical and both diagonals through the last move (row,col)
    public boolean checkForWin(int row, int col, Symbol symbol)
    {
        int[][] directions = {
                {0, 1},   // horizontal
                {1, 0},   // vertical
                {1, 1},   // main diagonal
                {1, -1}   // anti-diagonal
        };
        for(int[] dir : directions)
        {
            int count=1
                    + countInDirection(row, col, dir[0], dir[1], symbol)
                    + countInDirection(row, col, -dir[0], -dir[1], symbol);
            if(count>=size)
            {
                return true;
            }
        }
        return false;
    }

    public void print()
    {
        for(int row=0; row<size; row++)
        {
            StringBuilder line=new StringBuilder();
            for(int col=0; col<size; col++)
            {
                Symbol s=cells[row][col].getSymbol();
                char ch = s==Symbol.X ? 'X' : s==Symbol.O ? 'O' : '.';
                line.append(" ").append(ch).append(" ");
                if(col<size-1) line.append("|");
            }
            System.out.println(line);
            if(row<size-1)
            {
                System.out.println("-".repeat(size*4-1));
            }
        }
        System.out.println();
    }
}
