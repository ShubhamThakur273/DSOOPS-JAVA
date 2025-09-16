package com.Shubham.day39;
import java.util.Scanner;
public class fizz_buzz {
    public static void main(String args[]){
        for (int k = 1; k <= 20; k++) {
            if (k % 3 == 0 && k % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (k % 3 == 0) {
                System.out.println("Fizz");
            } else if (k % 5 == 0) {
                System.out.println("Buzz");
            }
        }
    }
}
