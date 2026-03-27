public class Segui_m_Most_Precious_Path_B25HW4 {
    public static void main(String[] args){
        int[][] lonelyMountain = {
                {35, 89, 52, 66, 82, 20, 95, 21},
                {79, 5, 14, 23, 78, 37, 40, 74},
                {32, 59, 17, 25, 31, 4, 16, 63},
                {91, 11, 77, 48, 13, 71, 92, 15},
                {56, 70, 47, 64, 22, 88, 67, 12},
                {83, 97, 94, 27, 65, 51, 30, 7},
                {10, 41, 1, 86, 46, 24, 53, 93},
                {96, 33, 44, 98, 75, 68, 99, 84}
        };
        int rows = 8;
        int cols = 8;

        int[][] gems = new int[rows][cols];
        int[][] previousVault = new int[rows][cols];

        // initialize first row
        for(int i = 0; i < cols; i++){
            gems[0][i] = lonelyMountain[0][i];
            previousVault[0][i] = -1;
        }
        for(int i = 1; i < rows; i++){
            for(int j = 0; j < cols; j++){
                int bestPrevious = gems[i - 1][j]; // previous gem value
                int bestCol = j; // previous col
                if(j > 0 && gems[i - 1][j - 1] > bestPrevious){ // down left
                    bestPrevious = gems[i - 1][j - 1];
                    bestCol = j - 1;
                }
                if(j < cols - 1 && gems[i - 1][j + 1] > bestPrevious){ // down right
                    bestPrevious = gems[i - 1][j + 1];
                    bestCol = j + 1;
                }
                gems[i][j] = lonelyMountain[i][j] + bestPrevious;
                previousVault[i][j] = bestCol;
            }
        }
        // collect gems from square on row 8
        int lastCol = 0;
        int max = gems[rows - 1][0];
        for(int j = 1; j < cols; j++){
            if(gems[rows - 1][j] > max){
                max = gems[rows - 1][j];
                lastCol = j;
            }
        }
        // create path
        int[] mostPreciousPath = new int[rows];
        int currCol = lastCol;
        for(int i = rows - 1; i >= 0; i--){
            mostPreciousPath[i] = currCol;
            currCol = previousVault[i][currCol];
        }
        // a) bilbo's starting square
        System.out.println("Most Precious Path:");
        System.out.printf("Bilbo's starting square: Row 1, Vault %d\n\n", mostPreciousPath[0] + 1);

        // b) path
        System.out.println("Bilbo's path:");
        int totalGems = 0;
        for(int i = 0; i < rows; i++){
            totalGems += lonelyMountain[i][mostPreciousPath[i]];
            System.out.printf("Row: %d; Vault: %d\n", i + 1, mostPreciousPath[i] + 1);
        }

        // c) total number of gems collected on the way
        System.out.printf("\nTotal Gems: %d gems\n", totalGems);

        // d) number of the vault wherein the King has secreted the Arkenstone
        System.out.printf("Vault with Arkenstone: %d\n", lastCol + 1);
    }
}
