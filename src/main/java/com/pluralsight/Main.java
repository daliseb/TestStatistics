package com.pluralsight;
public class Main {
    public static void main(String[] args){
       int[] scores = {20,50,35,82,96,55,80,53};
       int highest = 0;

       //this is where we compare
       for(int score : scores){
           highest = Math.max(highest, score);
       }
    }
}