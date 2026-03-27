import java.util.*;
import java.io.*;

public class Segui_m_Hashing_function_B25HW5 {
    /**
     * Levitin pg 269:
     * h <- 0;
     * for i <- 0 to s - 1
     *  do h <- (h * C + ord(c_i)) mod m
     *
     * h = computed hash value
     * s = length of the word being hashed
     * c_i = ith character of the word
     * ord(c) = numerical val of character c in the alphabet in use = (int)Char
     * C = constant larger than every ord(c_i)
     * m = modulus defining the size of our hash table
     */
    public static int hash(String s, int m){
        int h = 0;
        for(int i = 0; i < s.length(); i++){
            h = (h * 123 + (int)(s.charAt(i))) % m;
        }
        return h;
    }

    static class HashEntry{
        String word;
        int originalHashVal;

        HashEntry(String word, int originalHashVal){
            this.word = word;
            this.originalHashVal = originalHashVal;
        }
    }

    // check if entry exists on the table already
    public static boolean notOnTable(ArrayList<HashEntry> hashTable, String word){
        for(HashEntry entry : hashTable){
            if(entry != null && entry.word.equals(word)){
                return false;
            }
        }
        return true;
    }

    public static void closedHashing(ArrayList<HashEntry> hashTable, String word, int modulus){
        int ogIndex = hash(word, modulus);
        int index = ogIndex;

        if(notOnTable(hashTable, word)){
            while (hashTable.get(index) != null) {
                index = (index + 1) % modulus;
                if (ogIndex == index) {
                    break;
                }
            }
            if (hashTable.get(index) == null) {
                hashTable.set(index, new HashEntry(word, ogIndex));
            }
        }
    }

    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter name of file to be hashed: ");
        String fileName = scan.nextLine();

        System.out.print("Enter hash table size: ");
        int modulus = scan.nextInt();
        scan.nextLine();

        // create hash table
        ArrayList<HashEntry> hashTable = new ArrayList<>(modulus);
        for(int i = 0; i < modulus; i++){
            hashTable.add(null);
        }

        // parse through file
        try(BufferedReader file = new BufferedReader(new FileReader(fileName))){
            String line;
            while((line = file.readLine()) != null) {
                // clean line of everything that isn't a letter or '
                line = line.replaceAll("[^A-Za-z']", " ");

                // split line into words
                String[] words = line.split("\\s+");

                // hash words
                for(String word : words){
                    if(word.length() == 0){
                        continue;
                    }
                    closedHashing(hashTable, word, modulus);
                }
            }
        } catch (IOException e){
                System.err.println("Error reading file " + fileName);
        }

        // collecting data
        int nonEmptyAddr = 0;
        int notDrifted = 0;
        int openCell = 0;
        int[] hashCounts = new int[modulus];
        int[] drifts = new int[modulus];

        // display hash table
        for(int i = 0; i < hashTable.size(); i++){
            HashEntry entry = hashTable.get(i);
            if(entry == null){
                System.out.println(i + " " +"-1");
                openCell++;
            } else{
                System.out.println(i + " " + entry.word + " " + entry.originalHashVal);
                nonEmptyAddr++;
                // check if cell is not drifted
                if(entry.originalHashVal == i){
                    notDrifted++;
                }
                // count hash value recurrences
                hashCounts[entry.originalHashVal]++;

                // calculate drifting of each entry
                drifts[i] = i - entry.originalHashVal;
            }
        }

        // calculate load factor
        double loadFactor = (double) nonEmptyAddr / modulus;

        // print answers
        // a)
        System.out.printf("\na)\nThere are %d distinct entries in the hash table.\n", nonEmptyAddr);
        System.out.printf("Of these, %d land in their appropriate spots, i.e. without drifting.\n", notDrifted);
        System.out.printf("There are %d open cells in the hash table.\n", openCell);
        System.out.printf("The load factor (alpha) is thus %.3f for our hash table.\n", loadFactor);

        // b) longest empty area
        int largestStartPos = 0;
        int startPos = 0;
        int largestEndPos = 0;
        int currentEmptyArea = 0;
        int largestEmptyArea = -1;

        for(int i = 0; i < 2 * modulus; i++){
            int index = i % modulus;
            if(hashTable.get(index) == null){
                if(currentEmptyArea == 0){
                    startPos = index;
                }
                currentEmptyArea++;
                if(currentEmptyArea > largestEmptyArea){
                    largestEmptyArea = currentEmptyArea;
                    largestStartPos = startPos;
                    largestEndPos = (startPos + largestEmptyArea - 1) % modulus;
                }
            } else{
                currentEmptyArea = 0;
            }
        }
        System.out.printf("\nb)\nThe longest empty area in the table is %d cells long, starting at position %d to position %d (inclusive).\n", largestEmptyArea, largestStartPos, largestEndPos);

        // c) longest cluster (might wrap)
        int currentCluster = 0;
        int longestCluster = -1;
        int longestClusterStart = 0;
        int currentStart = 0;
        int longestClusterEnd = 0;

        for(int i = 0; i < 2 * modulus; i++){
            int index = i % modulus;
            HashEntry entry = hashTable.get(index);
            if(entry != null){
                // check clusters
                if(currentCluster == 0){
                    currentStart = index;
                }
                currentCluster++;
                if(currentCluster > longestCluster){
                    longestCluster = currentCluster;
                    longestClusterStart = currentStart;
                    longestClusterEnd = (currentStart + longestCluster - 1) % modulus;
                }
            } else{
                currentCluster = 0;
            }
        }
        System.out.printf("\nc)\nThe longest cluster is %d entries long:\n", longestCluster);
        System.out.printf("Position %d to position %d (inclusive)\n", longestClusterStart, longestClusterEnd);

        // d) hash value results from greatest number of distinct words, how many words have that hash value
        int mostOccuringHashVal = 0;
        int mostOccurences = -1;

        int furthestDrift = -1;
        int driftWordIndex = 0;

        for(int i = 0; i < modulus; i++){
            if(hashCounts[i] > mostOccurences){
                mostOccurences = hashCounts[i];
                mostOccuringHashVal = i;
            }
            if(drifts[i] > furthestDrift){
                furthestDrift = drifts[i];
                driftWordIndex = i;
            }
        }
        System.out.printf("\nd)\nHash Value %d occurs %d times\n", mostOccuringHashVal, mostOccurences);

        // e) furthest displaced word from actual hash value
        System.out.printf("\ne)\nThe word '%s' drifts more than any other word,\n", hashTable.get(driftWordIndex).word);
        System.out.printf("%d places from hash address %d all the way to position %d.\n", furthestDrift, hashTable.get(driftWordIndex).originalHashVal, driftWordIndex);
    }
}
