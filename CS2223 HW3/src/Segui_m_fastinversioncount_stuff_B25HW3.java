import java.util.*;

public class Segui_m_fastinversioncount_stuff_B25HW3 {
    public static int mergeSort(int[] arr){
        if(arr.length <= 1){
            return 0;
        }
        int midpoint = arr.length/2;
        int[] firstHalf = new int[midpoint];
        int[] secondHalf = new int[arr.length - midpoint];

        System.arraycopy(arr, 0, firstHalf, 0, midpoint); // copy A[0...[n/2]-1] to B[0...[n/2]-1]
        System.arraycopy(arr, midpoint, secondHalf, 0, midpoint); // copy A[[n/2]...n-1] to C[0...[n/2]-1]

        int left = mergeSort(firstHalf); // mergesort B[0...[n/2]-1]
        int right = mergeSort(secondHalf); // mergesort C[0...[n/2]-1]
        int merging = merge(firstHalf, secondHalf, arr); // merge(B, C, A)

        return left + right + merging;
    }

    public static int merge(int[] firstHalf, int[] secondHalf, int[] arr){
        int i = 0;
        int j = 0;
        int k = 0;
        int inversions = 0;
        while(i < firstHalf.length && j < secondHalf.length){ // while i < p && j < q
            if(firstHalf[i] <= secondHalf[j]){
                arr[k] = firstHalf[i];
                i++;
            } else{
                arr[k] = secondHalf[j];
                j++;
                inversions += (firstHalf.length - i);
            }
            k++;
        }
        if(i == firstHalf.length){
            while(j < secondHalf.length){
                arr[k] = secondHalf[j];
                j++;
                k++;
            }
        } else{
            while(i < firstHalf.length){
                arr[k] = firstHalf[i];
                i++;
                k++;
            }
        }
        return inversions;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("How long do you want your list of numbers to be?\n[press Enter for default (8 entries)]: ");
        String input = scan.nextLine();
        int entries;

        if(input.isEmpty()){
            entries = 8;
        } else{
            entries = Integer.parseInt(input);
        }

        System.out.println("Enter value for each entry:");
        int[] numbers = new int[entries];
        for(int i = 0; i < entries; i++){
            System.out.print("Entry #" + (i + 1) + ": ");
            numbers[i] = scan.nextInt();
        }

        int inversions = mergeSort(numbers);

        System.out.println("There are " + inversions + " inversions in this list.");
    }
}
