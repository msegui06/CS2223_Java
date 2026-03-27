import java.util.Random;
import java.util.Scanner;

public class DoubleTrouble {
    private Game game;

    public DoubleTrouble(){
        this.game = new Game();
    }

    public Game getGame(){
        return this.game;
    }

    public static void main(String[] args) {
        Random rand = new Random();
        DoubleTrouble trouble = new DoubleTrouble();
        Game game = trouble.getGame();
        Scanner scan = new Scanner(System.in);

        System.out.println("--------------------Welcome to Double Trouble!--------------------");
        System.out.println("Here's how to play:");
        System.out.println("1. On your turn, flip you desired number of same colored pieces");
        System.out.println("2. The goal is to be the player who flips the last piece");

        System.out.println("------------------Hit 'Enter' when ready to play!-----------------");
        String s = scan.nextLine();

        // choose who goes first
        System.out.println("--------------Who should go first? Select an option---------------");
        System.out.println("[0] You go first\n[1] Computer goes first\n[2] Flip a coin");
        int first = scan.nextInt();
        s = scan.nextLine();

        // flip a coin
        if(first == 2){
            int turn;
            int coin;
            System.out.println("-----------Let's flip a coin to decide who goes first!------------");
            System.out.println("[H]eads or [T]ails?");
            String choice = scan.nextLine();

            while(!choice.toLowerCase().equals("t") && !choice.toLowerCase().equals("h")){
                System.out.println("invalid input");
                System.out.println("[H]eads or [T]ails?");
                choice = scan.nextLine();
            }
            if(choice.toLowerCase().equals("h")){
                turn = 0;
            } else{ // if(choice.toLowerCase().equals("t"))
                turn = 1;
            }
            // flip a coin
            // heads = 0
            // tails = 1
            coin = rand.nextInt(2);

            if(turn == coin){
                first = 0; // player goes first
            } else{
                first = 1; // computer goes first
            }
        }


        System.out.println("----------------------------Current Board-------------------------");
        game.board();

        // current player's turn
        // player = 0
        // computer = 1;
        int currentPlayer = first;
        int piecesLeft = game.remainingPieces();
        if (first == 0){ // player goes first
            while(piecesLeft > 0){
                currentPlayer = 0;
                System.out.println("-----------------------------Your Turn!---------------------------");
                while(currentPlayer == 0){
                    System.out.println("Which pieces would you like to flip?");
                    System.out.print("Which color: [g]reen, [y]ellow, [r]ed: ");
                    String color = scan.nextLine();

                    System.out.print("Number of pieces to flip? (must be greater than 0): ");
                    int pieces = scan.nextInt();
                    s = scan.nextLine();

                    if(color.toLowerCase().equals("g") && pieces <= game.getGreen() && game.getGreen() > 0){
                        game.turnGreen(pieces);
                    } else if(color.toLowerCase().equals("y") && pieces <= game.getYellow() && game.getYellow() > 0){
                        game.turnYellow(pieces);
                    }  else if(color.toLowerCase().equals("r") && pieces <= game.getRed() && game.getRed() > 0){
                        game.turnRed(pieces);
                    } else{
                        System.out.println("invalid input");
                        currentPlayer--;
                    }

                    // check remaining pieces
                    piecesLeft = game.remainingPieces();
                    if(piecesLeft == 0){
                        break;
                    }

                    currentPlayer++;
                }

                System.out.println("\n----------------------------Current Board-------------------------");
                game.board();

                piecesLeft = game.remainingPieces();
                if(piecesLeft == 0){
                    break;
                }

                System.out.println("----------------Hit 'Enter' when ready to continue!---------------");
                s = scan.nextLine();

                System.out.println("--------------------------Computer's Turn!------------------------");
                game.computerMove();
                game.board();
                piecesLeft = game.remainingPieces();
            }
            // no more pieces remaining
            if (currentPlayer == 0){
                System.out.println("You win!");
            } else{
                System.out.println("You lose!");
            }
        } else{ // computer goes first
            while(piecesLeft > 0){
                currentPlayer = 1;
                System.out.println("--------------------------Computer's Turn!------------------------");
                game.computerMove();
                game.board();

                System.out.println("----------------Hit 'Enter' when ready to continue!---------------");
                s = scan.nextLine();

                piecesLeft = game.remainingPieces();
                if(piecesLeft == 0){
                    break;
                }

                currentPlayer--;
                System.out.println("-----------------------------Your Turn!---------------------------");
                game.board();
                while(currentPlayer == 0){
                    System.out.println("Which pieces would you like to flip?");
                    System.out.print("Which color: [g]reen, [y]ellow, [r]ed: ");
                    String color = scan.nextLine();

                    System.out.print("Number of pieces to flip? (must be greater than 0): ");
                    int pieces = scan.nextInt();

                    s = scan.nextLine();

                    if(color.toLowerCase().equals("g") && pieces <= game.getGreen() && game.getGreen() > 0){
                        game.turnGreen(pieces);
                    } else if(color.toLowerCase().equals("y") && pieces <= game.getYellow() && game.getYellow() > 0){
                        game.turnYellow(pieces);
                    }  else if(color.toLowerCase().equals("r") && pieces <= game.getRed() && game.getRed() > 0){
                        game.turnRed(pieces);
                    } else{
                        System.out.println("invalid input");
                        currentPlayer--;
                    }

                    // check remaining pieces
                    piecesLeft = game.remainingPieces();
                    if(piecesLeft == 0){
                        break;
                    }

                    currentPlayer++;
                }
                piecesLeft = game.remainingPieces();
                System.out.println("\n----------------------------Current Board-------------------------");
                game.board();

                System.out.println("----------------Hit 'Enter' when ready to continue!---------------");
                s = scan.nextLine();
            }
            // no more pieces
            if(currentPlayer == 0){
                System.out.println("You win!");
            } else{
                System.out.println("You lose!");
            }
        }
    }
}
