
import java.util.Scanner;

public class game
    {
        private Player player1;
        private Player player2;
        private Scanner sc;
        double random = Math.random();
        boolean firstIsPlayer1 = false;
    

public Game (Scanner sc)
    {
        this.sc = sc;
    }


public void play() 
    {
        System.out.println("Enter name:");
        
        String name1 = sc.nextLine();
    {
        System.out.println("Enter name2:");
        String name2 = sc.nextLine();
        player1 = new Player(name1, false);
        player2 = new Player(name2, false);
    }
	boolean playAgain = true;

while (playAgain)
    {
	    Board.populate();
        int pile = Board.getNumPieces();
       
        
        if(random < 0.5){
            firstIsPlayer1 = true;
        }
        else if(random >= 0.5){
            firstIsPlayer1 = false;
        } 

        (int)(Math.random() * 41) + 10;
    
        Player current;
        Player other;

    if (firstIsPlayer1);
    {
        current = player1;
        other = player2;
    }

    {
        current = player2;
        other = player1; 
    }

        System.out.println("Begin New Game:");
        System.out.println("Pile size currently at: + pile");
        System.out.println(current.getName() + "will go first");

    while (pile > 0)
    {
        System.out.println("there are" + pile + "pieces left.");

        int maxTake = Math.max(1, pile/2);
        int take = current.take.turns(sc, maxTake);
        Board.removePieces(take);
        pile = Board.getNumPieces();

    
    if (pile ==0)
        {
            System.out.println(current.getName() + "took the last piece. You lose :");
            System.out.println(other.getName() + "You Win!");
            other.incrScore();
            
            break;
        }
        Player temp = current;
        current = other;
        other = temp;
    }
    
        System.out.println("final scores");
        System.out.println(player1.getName() + ":" + player1.getScore());
        System.out.println(player2.getName() + ":" + player2.getScore());

        playAgain = playAgainPrompt();
    }

        System.out.println("thank you for playing!");  
    {
        System.out.println("do you want to play again? (yes/no)");
        String response = sc.nextLine().trim().toLowerCase();
        if(response.equals("no")){
            break;
        }
    }
    }
}




