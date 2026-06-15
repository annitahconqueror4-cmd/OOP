package vu.displayingtiming;

import java.util.Scanner;

public class DisplayingTiming {

    public static void main(String[] args) {
        
         Scanner input = new Scanner(System.in);
        
        System.out.print("Enter total seconds: ");
        int totalseconds = input.nextInt();
        
        int minutes = totalseconds / 60;
        
       int remainingSeconds = totalseconds % 60;
        
        System.out.println(totalseconds + "seconds = " + minutes + "minute(s) and " + remainingSeconds + " second(s)");
        
        input.close();
    }

    }

