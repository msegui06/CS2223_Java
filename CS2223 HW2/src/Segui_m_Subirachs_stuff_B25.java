public class Segui_m_Subirachs_stuff_B25 {
    /*
    {1, 14, 14, 4,
     11, 7, 6, 9,
     8, 10, 10, 5,
     13, 2, 3, 15}

     rows = cols = 33
    */

    /**
     * counts the number of subsets of any number of elements that sum to the magic number (33)
     * @param square = subirach's magic square
     * @param value = sum goal
     * @param subsetSize = subset size
     * @param numElements = number of currently summed elements
     * @param index = current position in square
     * @param sum = sum of currently selected elements
     * @return number of subsets of indicated subsetSize that sum to the magic number (33)
     */
    public static int countSubsets(int[] square, int value, int subsetSize, int numElements, int index, int sum){
        // the number of summed elements is the same as the indicated subset size
        if(numElements == subsetSize){
            if(sum == value){ // elements sum to given value
                return 1;
            } else{ // elements don't sum to 33
                return 0;
            }
        }
        // check combinations with rest of elements of magic square
        int combos = 0;
        for(int i = index; i < square.length; i++){
            // add next element to current sum and increment numElements
            combos += countSubsets(square, value, subsetSize, numElements + 1, i + 1, sum + square[i]);
        }
        return combos;
    }

    public static void printSubsets(int[] square, int value){
        for(int i = 1; i <= square.length; i++){
            int combos = countSubsets(square, value, i, 0, 0, 0);
            System.out.println("There are " + combos + " combinations for a subset of " + i + " elements that sum to magic number 33.");
        }
    }

    public static void printOccurances(int[] square, int[] frequencies){
        // print all possible sums until the largest possible sum (132)
        for(int i = 0; i <= 132; i++){
            int numOccurs = 0;
            for(int j = 1; j <= square.length; j++){
                numOccurs += countSubsets(square, i, j, 0, 0, 0);
            }
            System.out.println(i + " occurs " + numOccurs + " times.");
            // add sum occurances to frequencies
            frequencies[i] += numOccurs;
        }
    }

    public static int mostFrequent(int[] frequencies){
        int mostFrequentSum = 0; // sum that occurs the most often
        for(int i = 0; i < frequencies.length; i++){
            if(frequencies[i] > frequencies[mostFrequentSum]){
                mostFrequentSum = i;
            }
        }
        return mostFrequentSum;
    }

    public static void main(String[] args){
        int[] square = {1, 14, 14, 4, 11, 7, 6, 9, 8, 10, 10, 5, 13, 2, 3, 15};
        int combos4 = 0;
        // 4-element combos that equal 33
        for (int i = 0; i < square.length; i++){
            for (int j = i + 1; j < square.length; j++){
                for (int k = j + 1; k < square.length; k++){
                    for (int l = k + 1; l < square.length; l++){
                        if(square[i] + square[j] + square[k] + square[l] == 33){
                            combos4++;
                        }
                    }
                }
            }
        }
        System.out.println("There are " + combos4 + " 4-element combinations that have the same sum (33) as the rows/columns, etc.");

        // any-element combo that equals 33
        System.out.println();
        printSubsets(square, 33);

        // all possible sums and the number of times they
        System.out.println();
        int[] frequencies = new int[133];
        printOccurances(square, frequencies);

        // find most frequent sum of all possible combinations
        int mostFrequentSum = mostFrequent(frequencies);
        System.out.println("\n" + mostFrequentSum + " is the most frequent sum with " + frequencies[mostFrequentSum] + " occurances.");
        System.out.println("66 is the midpoint between 0 and 132, and looking at the frequency data, the data shows it creates a bell curve.");
    }
}
