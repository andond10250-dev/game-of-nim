
import java.util.Scanner;

public class GameOfNim
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
	
System.out.println("Welcome to the Game of Nim");

Board.populate(); 
    
     Game nim = new Game(); 
     nim.play();
}
}