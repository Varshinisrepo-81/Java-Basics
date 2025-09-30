package main;
import java.util.*;

public class recursive_armstrong {
    static int length;
    // Armstrong number with recursive call
    public static int armstrong_num(int num){
        if(num == 0) {
            return 0;
        }
        int remainder = num % 10;
        return (int)(Math.pow(remainder, length)) + armstrong_num(num / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        length = Integer.toString(num).length();
        int output = armstrong_num(num);		
        System.out.println(num == output ? num + " is Armstrong" : num + " is not an Armstrong number");
    }
}
