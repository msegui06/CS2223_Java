import java.util.*;
public class Segui_m_Gauss_Jordan_elimination_B25HW4 {
    public static double[] gaussJordanElimination(double[][] matrix){
        int n = matrix.length;
        for(int i = 0; i < n; i++){
            int pivotrow = i;
            for(int j = i + 1; j < n; j++){ // look for pivot
                if(Math.abs(matrix[j][i]) > Math.abs(matrix[pivotrow][i])){
                    pivotrow = j;
                }
            }
            for(int k = 0; k < matrix[0].length; k++){ // swap pivot row w/ current
                double holder = matrix[i][k];
                matrix[i][k] = matrix[pivotrow][k];
                matrix[pivotrow][k] = holder;
            }
            // make pivot of pivot row 1
            double pivot = matrix[i][i];
            for(int l = 0; l < n + 1; l++){
                matrix[i][l] /= pivot;
            }
            for(int j = 0; j < n; j++){ // make current pivot in row the only pivot in the column
                if(j != i){ // if not pivot
                    double x = matrix[j][i];
                    for(int k = 0; k < n + 1; k++){
                        matrix[j][k] -= matrix[i][k] * x;
                    }
                }
            }
        }
        double[] answers = new double[n];
        for(int i = 0; i < n; i++){
            answers[i] = matrix[i][n];
            System.out.println(Arrays.toString(matrix[i]));
        }

        return answers;
    }

    public static void main(String[] args) {
        double[][] matrix = {
                {1, 1, 1, 1, 1, 1, 1, 1, 1, 122},
                {1, 1, 1, 1, 1, -1, -1, -1, -1, -88},
                {1, -1, 1, -1, 1, -1, 1, -1, 1, 32},
                {1, 1, 0, 0, 0, 0, 0, 0, 0, 3},
                {0, 0, 1, 1, 0, 0, 0, 0, 0, 7},
                {0, 0, 0, 0, 1, 1, 0, 0, 0, 18},
                {0, 0, 0, 0, 0, 0, 0, 1, 1, 76},
                {1, 1, -1, 1, 1, -1, 1, 1, -1, 0},
                {9, -8, 7, -6, 5, -4, 3, -2, 1, 41}
        };

        double[] answers = gaussJordanElimination(matrix);
        for(int i = 0; i < answers.length; i++){
            System.out.printf("X%d = %.0f\n", i + 1, answers[i]);
        }
    }
}
