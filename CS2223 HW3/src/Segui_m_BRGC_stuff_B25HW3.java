import java.util.*;

public class Segui_m_BRGC_stuff_B25HW3 {
    static String[] children = {"Alice", "Bob", "Chris", "Dylan", "Eve"};

    public static List<String> brgc(int n){
        // if n = 1 make list L containing bit strings 0 and 1 in this order
        if(n == 1){
            List<String> list = new ArrayList<>();
            list.add("0");
            list.add("1");
            return list;
        }
        // else generate list L1 of bit strings of size n − 1 by calling BRGC(n − 1)
        List<String> list1 = brgc(n-1);

        // copy list L1 to list L2 in reversed order
        List<String> list2 = new ArrayList<>(list1);
        Collections.reverse(list2);

        // add 0 in front of each bit string in list L1
        for(int i = 0; i < list1.size(); i++){
            list1.set(i, "0" + list1.get(i));
        }

        // add 1 in front of each bit string in list L2
        for(int i = 0; i < list2.size(); i++){
            list2.set(i, "1" + list2.get(i));
        }

        // append L2 to L1 to get list L
        list1.addAll(list2);

        return list1;
    }

    /*
    Children:
        bit 0 = Alice
        bit 1 = Bob
        bit 2 = Chris
        bit 3 = Dylan
        bit 4 = Eve
     */

    public static List<String> moveChildren(List<String> brgc, String[] children){
        List<String> order = new ArrayList<>();
        order.add("-");
        for(int i = 1; i < brgc.size(); i++){
            String prevBit = brgc.get(i-1);
            String nextBit = brgc.get(i);
            // find switched bit
            for(int j = 0; j < prevBit.length(); j++){
                if(prevBit.charAt(j) != nextBit.charAt(j)){
                    if(nextBit.charAt(j) == '1'){
                        order.add(children[j] + " in");
                    } else{
                        order.add(children[j] + " out");
                    }
                    break;
                }
            }
        }
        return order;
    }

    public static String childrenInPhoto(String grayCode, String[] children){
        String kids = "";
        for(int i = 0; i < grayCode.length(); i++){
            if(grayCode.charAt(grayCode.length() - 1 - i) == '1'){
                if(!kids.isEmpty()){
                    kids += ", ";
                }
                kids += children[i];
            }
        }
        if(kids.isEmpty()){
            return "-";
        }
        return kids;
    }

    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("How many children do you have?");
        int numChildren = scan.nextInt();
        scan.nextLine();

        String[] children = new String[numChildren];
        System.out.println("What are their names?");
        for(int i = 0; i < numChildren; i++){
            System.out.print("Child #" + (i+1) + ": ");
            children[i] = scan.nextLine();
        }

        List<String> brgc = brgc(numChildren);
        List<String> childrenOrder = moveChildren(brgc, children);

        /*
        Table format:
        Index | Gray Code | Child(ren) in Photo | Action
        1 | 0001 | Alice | Alice in
        2 | 0011 | Bob & Alice | Bob in
        3 | 0010 | Bob | Alice out
        4 | 0110 | Chris & Bob | Chris in
        5 | 0111 | Chris & Bob & Alice | Alice in
        6 | 0101 | Chris & Alice | Bob out
         */
        /*
        Children:
            bit 0 = Alice
            bit 1 = Bob
            bit 2 = Chris
            bit 3 = Dylan
            bit 4 = Eve
        */
        System.out.printf("\n%-5s %-10s %-30s %-15s\n", "Index", "Gray Code", "Child(ren) in Photo", "Action");

        for(int i = 0; i < brgc.size(); i++){
            String grayCode = brgc.get(i);
            String kids = childrenInPhoto(grayCode, children);
            String action = childrenOrder.get(i);
            System.out.printf("%-5d %-10s %-30s %-15s\n", i, grayCode, kids, action);
        }

        System.out.println("\nThis pattern is the same as the Tower of Hanoi!");
    }
}
