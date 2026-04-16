package com.pluralsight;

public class Dice {
//EXERCISE 2
//Create a new Java application called roll-the-dice.
//Step 1
//You will program an application that will roll a pair of dice 100 times. Display the value
//of the two dice each time they are rolled. Count how many times the numbers 2, 4, 6
//and 7 are rolled and display the result.
//To make this work, you need to create a class named Dice and add a method named
//roll() that generates a random number between 1 and 6. You can generate a
//random number within a range using the following algorithm:
//int randomNumber = (int)(Math.random() * maxValue) + minValue;

    public Dice() {
       // this.randomNumber = (int)(Math.random() * maxValue) + minValue;
    }
    public int roll() {
        return (int)(Math.random() * 6) + 1;
    }
}
