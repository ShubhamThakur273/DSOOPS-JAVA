package com.Shubham.day42;
public class LargestInEachRow {
    public static void main(String[] args) {
        int[][] arr = {
                {3, 5, 9},
                {1, 2, 3}
        };
        for (int i = 0; i < arr.length; i++) {
            int max = arr[i][0];
            for (int j = 1; j < arr[i].length; j++) {
                if (arr[i][j] > max) {
                    max = arr[i][j];
                }
            }
            System.out.println("Largest element in row " + (i + 1) + " is: " + max);
        }
    }
}
