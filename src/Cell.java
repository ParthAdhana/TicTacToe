public class Cell {
    private int row;
    private int col;
    private Symbol symbol=Symbol.EMPTY;

    public boolean isEmpty()
    {
        return this.symbol==Symbol.EMPTY;
    }
    public void mark(Symbol symbol)
    {
        this.symbol=symbol;
    }
    public Symbol getSymbol()
    {
        return this.symbol;
    }


}
