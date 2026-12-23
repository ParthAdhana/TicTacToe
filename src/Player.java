public class Player {
    private Symbol symbol;
    private String name;
    Player(Symbol symbol, String name)
    {
        this.symbol=symbol;
        this.name=name;
    }
    public Symbol getSymbol()
    {
        return this.symbol;
    }

}
