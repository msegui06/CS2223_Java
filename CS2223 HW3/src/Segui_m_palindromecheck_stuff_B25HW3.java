import java.util.*;
public class Segui_m_palindromecheck_stuff_B25HW3 {
    /**
     * takes a string and flips it, removing any non-letter characters
     * @param s - string to be modified
     * @return - s flipped, without non-letter characters
     */
    public static String flip(String s) {
        if(s.length() < 2){ // base case: only one letter left
            if(Character.isLetter(s.charAt(0))){
                return s;
            } else{
                return "";
            }
        }
        if(Character.isLetter(s.charAt(0))){ // current first character is a letter
            // check remaining characters if they are letters
            return flip(s.substring(1)) + s.charAt(0);
        }
        // first character is not a letter
        return flip(s.substring(1));
    }

    /**
     * remove non-letter characters from a given string
     * @param s - string to be modified
     * @return s without non-letter characters
     */
    public static String clean(String s){
        if(s.length() < 2){ // base case: only one letter left
            if(Character.isLetter(s.charAt(0))){
                return s;
            } else{
                return "";
            }
        }
        if(Character.isLetter(s.charAt(0))){ // current first character is a letter
            return s.charAt(0) + clean(s.substring(1));
        }
        // first character is not a letter
        return clean(s.substring(1));
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a string to be checked if it is a palindrome: ");
        String palindrome = scan.nextLine();

        String cleaned = clean(palindrome);
        String flipped = flip(palindrome);

        if(cleaned.equals(flipped)){ // is a palindrome -> not case-sensitive
            System.out.println("The string is a palindrome!");
        } else { // isn't a palindrome -> case-sensitive
            System.out.println("The string is not a palindrome!");
        }
    }
}
