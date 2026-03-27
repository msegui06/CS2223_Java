import java.util.*;

public class Segui_m_easyinversioncount_stuff_B25HW3 {
    public static int countInversions(int[] arr) {
        int inversions = 0;
        for(int i = 1; i < arr.length; i++) {
            int hold = arr[i];
            int j = i - 1;
            while(j >= 0 && arr[j] > hold) {
                arr[j+1] = arr[j];
                j--;
                inversions++;
            }
            arr[j + 1] = hold;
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

        int inversions = countInversions(numbers);

        System.out.println("There are " + inversions + " inversions in this list.");
    }
}
