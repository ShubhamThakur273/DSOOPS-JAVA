package com.Shubham.day40;

public class staircase
{
    public static void main(String args[]){
        String name="SHUBHAM";
        int len=name.length();
        for(int i=0;i<len;i++){
            for(int j=i;j<len;j++){
                char ch=name.charAt(j);
                System.out.print(ch);
            }
            System.out.println( );
        }
    }
}