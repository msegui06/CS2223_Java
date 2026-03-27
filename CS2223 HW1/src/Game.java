import java.util.Random;

public class Game {
    Random rand = new Random();
    private int green;
    private int yellow;
    private int red;

    public Game(){
        this.green = 3;
        this.yellow = 7;
        this.red = 5;
    }

    // return num green pieces left
    public int getGreen() {
        return green;
    }

    // return num yellow pieces left
    public int getYellow() {
        return yellow;
    }

    // return num red pieces left
    public int getRed() {
        return red;
    }

    /**
     * turns the amount of pieces indicated by the player
     * @param pieces player wants to turn
     */
    public void turnGreen(int pieces){
        if(pieces > this.green){ // tries to turn more pieces than there are
            System.out.print("Invalid move");
        } else{ // valid num pieces turned
            this.green -= pieces;
        }
    }

    /**
     * turns the amount of pieces indicated by the player
     * @param pieces player wants to turn
     */
    public void turnYellow(int pieces){
        if(pieces > this.yellow){ // tries to turn more pieces than there are
            System.out.print("Invalid move");
        } else{ // valid num pieces turned
            this.yellow -= pieces;
        }
    }

    /**
     * turns the amount of pieces indicated by the player
     * @param pieces player wants to turn
     */
    public void turnRed(int pieces){
        // tries to turn more pieces than there are
        if(pieces > this.red){
            System.out.print("Invalid move");
        } else{ // valid num pieces turned
            this.red -= pieces;
        }
    }

    /**
     * @return 1 if the board is in winning position, 0 if the board is not in winning position
     */
    public int winningPosition(){
        // 1 = winning position
        // 0 = not winning positon
        return green ^ yellow ^ red;
    }

    public int remainingPieces(){
        return this.green + this.yellow + this.red;
    }

    // computer's moves
    public void computerMove(){
        if(this.green == 0 && this.yellow == 0 && this.red == 0){
            return;
        }
        int position = winningPosition();

        // board is in a winning position
        if(position != 0) {
            if (this.green > (this.yellow ^ this.red)){ // there's enough green for the winning strategy
                int pieces = this.green - (this.yellow ^ this.red); // flip enough pieces to set position to 0
                turnGreen(pieces);
            } else if(this.yellow > (this.green ^ this.red)){ // there's enough red for the winning strategy
                int pieces = this.yellow - (this.green ^ this.red); // flip enough pieces to set position to 0
                turnYellow(pieces);
            } else{ // this.red > (this.yellow ^ this.green) -> there's enough green for the winning strategy
                int pieces = this.red - (this.green ^ this.yellow); // flip enough pieces to set position to 0
                turnRed(pieces);
            }
        } else{ // position == 0 <- not in winning position -> make a random move
            if (this.green > 0){
                int pieces = rand.nextInt(this.green) + 1;
                turnGreen(pieces);
            } else if(this.yellow > 0){
                int pieces = rand.nextInt(this.yellow) + 1;
                turnYellow(pieces);
            }  else{
                int pieces = rand.nextInt(this.red) + 1;
                turnRed(pieces);
            }
        }
    }

    /*
        g
       g g
      y y y
     y y y y
    r r r r r
     */
    public void board(){
        String board = "";
        int numGreen = this.green;
        int numYellow = this.yellow;
        int numRed = this.red;
        System.out.println("There are " + this.green + " green positions in your board.");
        System.out.println("There are " + this.yellow + " yellow positions in your board.");
        System.out.println("There are " + this.red + " red positions in your board.");

        // visual representation?
        for(int i = 0; i < 5; i++){
            for(int j = i + 1; j < 5; j++){
                board += " ";
            }
            if(i > 3){ // red pieces
                for(int j = 0; j < i + 1; j++){
                    if(numRed > 0){
                        board += "r ";
                        numRed--;
                    } else{
                        board += "x ";
                    }
                }
            } else if(i > 1){ // yellow pieces
                for(int j = 0; j < i + 1; j++){
                    if(numYellow > 0){
                        board += "y ";
                        numYellow--;
                    } else{
                        board += "x ";
                    }
                }
            } else{ // green pieces
                for(int j = 0; j < i + 1; j++){
                    if(numGreen > 0){
                        board += "g ";
                        numGreen--;
                    } else{
                        board += "x ";
                    }
                }
            }
            board += "\n";
        }
        System.out.println(board);
    }
}
