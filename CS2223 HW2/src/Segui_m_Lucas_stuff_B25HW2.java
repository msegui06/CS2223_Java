import java.util.Scanner;

public class Segui_m_Lucas_stuff_B25HW2 {
    // L(0) = 2
    // L(1) = 1
    // L(n) = L(n - 1) + L(n - 2) for n > 1
    public static int lucasNumber(int n){
        if(n == 0){
            return 2;
        }
        if(n == 1){
            return 1;
        }
        return lucasNumber(n - 1) + lucasNumber(n - 2);
    }

    public static String printLucas(int n){
        if(n == 1){
            return "2,1";
        }
        return printLucas(n - 1) + "," + lucasNumber(n);
    }

    // L(0) = 4
    // L(1) = 5
    // L(n) = L(n - 1) + L(n - 2) for n > 1
    public static int customNumber(int n){
        if(n == 0){
            return 4;
        }
        if(n == 1){
            return 5;
        }
        return customNumber(n - 1) + customNumber(n - 2);
    }

    public static String printCustom(int n) {
        if (n == 1) {
            return "4,5";
        }
        return printCustom(n - 1) + "," + customNumber(n);
    }

    /*
    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd 'at' HH:mm:ss z");
    Date date = new Date(System.currentTimeMillis());
    System.out.println(formatter.format(date));

     */

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a value: ");
        int n =  scan.nextInt();
        String lucasNum = printLucas(n);
        System.out.println(lucasNum);
        System.out.println("Lucas is also known for his invention of the 'Tower of Hanoi' puzzle");

        // time analysis up to 40 Lucas Numbers
        System.out.println("\nAnalysis of first 40 Lucas Numbers:");
        System.out.println("n L(n) Time(ms) L(n+1)/L(n) Time(L(n+1))/Time(L(n))");

        int prevLnum = 0;
        long prevTime = 0;
        for(int i = 0; i <= 40; i++){
            long startTime = System.currentTimeMillis();
            int num = lucasNumber(i);
            long endTime = System.currentTimeMillis();
            long totalTime = endTime - startTime;
            double numRatio;
            double timeRatio;

            if(i > 0){
                numRatio = (double) num / prevLnum;
            } else{
                numRatio = 0;
            }

            if(i > 0 && prevTime > 0){
                timeRatio = (double) totalTime / prevTime;
            } else{
                timeRatio = 0;
            }

            System.out.println(i + "\t" + num + "\t" + totalTime + "\t" + numRatio + "\t" + timeRatio);
            prevLnum = num;
            if(prevTime == 0){
                prevTime = 1;
            } else{
                prevTime = totalTime;
            }
        }
        System.out.println("\nThe ratio of successive calculations grow to represent the Golden Ratio (1.618)");
        System.out.println("The ratio of successive calculation times grow to represent log(x)");
        System.out.println("The order of growth of the algorithm is O(2^n)");

        // custom sequence with N(0) = 4 and N(1) = 5
        System.out.println("\nCustom Sequence Analysis:");
        System.out.println("Custom Sequence up to 6 numbers: " + printCustom(6));

        System.out.println("n C(n) Time(ms) C(n+1)/C(n) Time(C(n+1))/Time(C(n))");
        int prevCnum = 0;
        long prevCTime = 0;
        for(int i = 0; i <= 40; i++){
            long startTime = System.currentTimeMillis();
            int num = lucasNumber(i);
            long endTime = System.currentTimeMillis();
            long totalTime = endTime - startTime;
            double numRatio;
            double timeRatio;

            if(i > 0){
                numRatio = (double) num / prevCnum;
            } else{
                numRatio = 0;
            }

            if(i > 0 && prevCTime > 0){
                timeRatio = (double) totalTime / prevCTime;
            } else{
                timeRatio = 0;
            }

            System.out.println(i + "\t" + num + "\t" + totalTime + "\t" + numRatio + "\t" + timeRatio);
            prevCnum = num;
            if(prevCTime == 0){
                prevCTime = 1;
            } else{
                prevCTime = totalTime;
            }
        }
        System.out.println("\nThe custom sequence ratio of successive calculations grow to represent the Golden Ratio (1.618), same as the previous sequence");
        System.out.println("The custom sequence ratio of successive calculation times grow to represent log(x), also same as the previous sequence");
        System.out.println("The order of growth of the algorithm is still O(2^n), same as the previous sequence");
    }
}