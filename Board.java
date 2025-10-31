
public class Board
{
    private static int pieces;

    public static void populate()
    {
        pieces = (int)(Math.random() * 41) + 10;
    }

    public static int getNumPieces()
    {
        Return pieces;
    }

    public static void removePieces(int num)
    {
    pieces -= num;
    if (pieces < 0);
    {
    pieces = 0;
    }
    }

}
