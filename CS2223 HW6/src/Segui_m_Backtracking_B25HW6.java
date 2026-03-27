import java.util.*;

public class Segui_m_Backtracking_B25HW6 {
    public static class Board{
        int[] positions;

        Board(int[] positions){
            this.positions = positions;
        }

        public String toString(){
            String output = "(";
            for(int i = 0; i < positions.length - 1; i++){
                output += positions[i] + " ";
            }
            output += positions[positions.length - 1] + ")";
            return output;
        }
    }

    // 1.
    /**
     * @param board (possibly partial) positions of Queens on the board
     * @param n num of arguments
     * @return TRUE IFF no two Queens attack each other
     */
    public static boolean isLegalPosition(Board board, int n){
        int[] boardPositions = board.positions;

        for(int i = 0; i < n; i++){
            if (boardPositions[i] == 0) continue;
            for(int j = i + 1; j < n; j++){
                if (boardPositions[j] == 0) continue;

                // check queens are not in the same column
                if(boardPositions[i] == boardPositions[j]) return false;

                // check diagonals
                if(Math.abs(i - j) == Math.abs(boardPositions[i] - boardPositions[j])) return false;
            }
        }
        return true;
    }

//    // did not work -> started producing illegal solutions
//    public static boolean isLegalPositionOptimized(Board board){
//        int[] boardPositions = board.positions;
//        int n = board.positions.length;
//        // check if there are any queens starting bottom up
//        int lastRow = -1; // last row to have a queen on the board
//        for(int i = n - 1; i >= 0; i--){
//            if(boardPositions[i] != 0){
//                lastRow = i;
//                break;
//            }
//        }
//        if(lastRow <= 0) return true; // empty board is always legal
//
//        // continue like before starting at the last legal row
//        for(int j = 0; j < lastRow; j++){
//            if (boardPositions[j] == 0) continue;
//            // same col
//            if(boardPositions[j] == boardPositions[lastRow]) return false;
//            // diagonal
//            if(Math.abs(j - lastRow) == Math.abs(boardPositions[j] - boardPositions[lastRow])) return false;
//        }
//        return true;
//    }

    // 2.
    public static int[] successor(int[] board, int n){
        // copy current board
        int[] successorPositions = board.clone();
        // create next position regardless of legal or not, starting from the bottom
        for(int i = n - 1; i >= 0; i--){
            if(successorPositions[i] < n){
                successorPositions[i]++;
                // fill rest of positions w/ 0s
                for(int j = i + 1; j < n; j++){
                    successorPositions[j] = 0;
                }
                return successorPositions;
            }
        }
        return null;
    }
    /**
     * @param board current Queen positions
     * @param n num of arguments
     * @return a board/position/array that represents the next legal position, or (0_1, 0_2,...0_n) if no legal position succeeds "board"
     */
    public static Board nextLegalPosition(Board board, int n){
        int[] next = successor(board.positions, n);
        // keep backtracking until there is no legal board
        while(next != null){
            Board successor = new Board(next);
            if(isLegalPosition(successor, n)){
                return successor;
            }
            next = successor(next, n);
        }
        // no legal positions
        return null;
    }

    // check if the board is complete or a partial solution
    public static boolean isNotPartialPostion(Board board){
        for(int position : board.positions){
            if(position == 0) return false;
        }
        return true;
    }

    // 4.
    public static int countSolutions(int n){
        int[] positions = new int[n];
        Board board = new Board(positions);
        int count = 0;

        while(true){
            board = nextLegalPosition(board, n);
            if(board == null) break;
            if(isNotPartialPostion(board)){
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        // 2.
        System.out.println("2.\nNo, the next legal position from a legal position will not always add a Queen to the next rank.\nThis is because there can exist a column in the same rank that also is a legal position to place the Queen");

        // 3.
        System.out.println("\n3.\nHere are the \"first\" solutions to the n-Queen's Problem for n = 4...100:");
        for(int i = 4; i <= 100; i++){
            Board board = new Board(new int[i]);
            Board nextSolution;

            while(true){
                nextSolution = nextLegalPosition(board, i);
                if(nextSolution == null) break;
                if(isNotPartialPostion(nextSolution)){
                    System.out.println("n = " + i + ": " + nextSolution);
                    break;
                }
                board = nextSolution;
            }

        }
        System.out.println("No, our solution to the 8-Queen problem was not the first one.");

        // 4.
        System.out.println("\n4.");
        for(int i = 4; i <= 20; i++){
            int solutions = countSolutions(i);
            System.out.printf("There are %d solutions to the %d-Queens Problem.\n", solutions, i);
        }
        System.out.println("We are going to want increased efficiency because it will reduce the processing time/time complexity of the function");
    }
}
