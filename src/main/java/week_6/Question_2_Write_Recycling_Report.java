package week_6;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static input.InputUtils.intInput;
import static input.InputUtils.positiveIntInput;

/**
You work for a recycling company.
You’d like to collect some statistics on how much each of the houses on a certain street is recycling.

 Each house has to use crates for their recycling. Your program will count the number of crates set out by each house.

 This street is a little unusual since it only has 8 houses, and the city planner must have been a computer programmer,
 since the house numbers are 0, 1, 2, 3, 4, 5, 6, and 7.

  (Hint – the house numbers are the same as array element indexes.)

 Write a program that asks for the number of recycling crates set out by each house.

 You should store, and process this data, in an array.

 DON'T use an ArrayList or LinkedList!

 Analyse your data and determine:
 * How many recycling crates, in total, from all the houses on the street?
 * What is the largest number of crates set out by any house?
 * What is the smallest number of crates set out by any house?
 * Which house had the most recycling? Display that house number.
 
 Finish the methods that do these calculations.
 Write your methods so that they work for any number of houses.
 
 Add code so that it writes the data as a report to a file.
 The report file should look like this example.
 Note that it should use "crate" for 1 crate, "crates" otherwise.
 
House 0 recycled 1 crate
House 1 recycled 2 crates
House 2 recycled 1 crate
House 3 recycled 2 crates
House 4 recycled 3 crates
House 5 recycled 3 crates
House 6 recycled 2 crates
House 7 recycled 1 crate
Total crates recycled: 15
 
 Add try-catch blocks for IOException in the writeReport method.
 The try-with-resources version is recommended.

 */

public class Question_2_Write_Recycling_Report {
    
    
    public static void main(String[] args) {
        new Question_2_Write_Recycling_Report().recycling();
    }
    
    public void recycling() {
        
        int numberOfHouses = 8;    // you may change this value for testing. Your program should work for any number of houses.
        
        int[] cratesPerHouse = getRecyclingPerHouse(numberOfHouses);
        int totalCrates = calculateTotal(cratesPerHouse);
        int maxCrates = calculateMax(cratesPerHouse);
        int minCrates = calculateMin(cratesPerHouse);
        int houseWithMostRecycling = calculateHouseWithMostRecycling(cratesPerHouse);
        
        System.out.println("Total crates from all houses = " + totalCrates);
        System.out.println("Max crates at any house = " + maxCrates);
        System.out.println("Min crates at any house = " + minCrates);
        System.out.println("House with most recycling = " + houseWithMostRecycling);
    
        String filename = "recycling_report.txt";
    
        writeReport(cratesPerHouse, totalCrates, filename);
    }
    
    
    public int[] getRecyclingPerHouse(int houses) {

        // this method should work for any value of the houses variable.

        // Creating new int Array that will store number of crates for each house
        int[] cratesPerHouse = new int[houses];

        // loop for the number of houses and ask user to enter in number of crates each time
        for (int houseNumber = 0; houseNumber < houses; houseNumber++) {
            int crates = positiveIntInput("How many crates for house " + houseNumber + "?");
            cratesPerHouse[houseNumber] = crates; // stores user input into Array at [houseNumber] index
        }

        return cratesPerHouse;  // Returning int Array to main method.
    }
    
    
    public int calculateTotal(int[] cratesPerHouse) {
        //  calculate and return the total.
        //  Add up all of the numbers in the array and return the total.
        //  This method should work for any length cratesPerHouse array.

        int total = 0;

        for (int number : cratesPerHouse) {
            total += number;
        }

        return total;
    }
    
    
    public int calculateMax(int[] cratesPerHouse) {
        // identify the largest number in the array.
        // this method should work for any length cratesPerHouse array.
        // You can assume that the cratesPerHouse array contains at least one number.

        /*From class zoom session*/
        // assume first element is the largest
        int largestValue = cratesPerHouse[0];

        for (int crateCount : cratesPerHouse) {
            if (crateCount > largestValue) {
                // the current element is larger than any other value we've seen so far
                largestValue = crateCount; // replace current largest value with the current element
            }

        }
        return largestValue;
    }
    
    
    public int calculateMin(int[] cratesPerHouse) {
        // identify the smallest number in the array.
        // this method should work for any length cratesPerHouse array.
        // You can assume that the cratesPerHouse array contains at least one number.

        // assume the first element is the smallest
        int smallestValue = cratesPerHouse[0];

        for (int crateCount : cratesPerHouse) {
            if (crateCount < smallestValue) {
                // the current element is smaller than any other value we've seen so far
                smallestValue = crateCount; // replace current smallest value with the current element
            }

        }

        return smallestValue;
    }
    
    
    public int calculateHouseWithMostRecycling(int[] cratesPerHouse) {

        // identify the largest number in the array. This will define the value of the index with
        // the largest value, which in turn will give us the house number with the largest value. Index
        // will be the same as the house number, since house numbers start from 0 to 7.

        // Example: if cratesPerHouse is { 1, 0, 3, 0, 2 } the max is 3, and the largest value
        // is in position 2 of the array. So this method should return 2.


        // Assume first house has the largest value
        int largestValue = cratesPerHouse[0];
        // Assume index of the largest value is 0
        int indexOfLargestValue = 0;

        // Same code as calculateMax method
        // Getting largest value number in the array.
        // largest value is the house with the most amount of crates
        for (int crateCount : cratesPerHouse) {
            if (crateCount > largestValue) {
                largestValue = crateCount;
            }
        }

        // loop through all elements until one of the element's value matches largestValue
        for (int houseNumber = 0 ; houseNumber < cratesPerHouse.length ; houseNumber++) {
            if (cratesPerHouse[houseNumber] == largestValue) {
                indexOfLargestValue = houseNumber;
                break;
            }
        }

        return indexOfLargestValue;
    }
    
    
    public void writeReport(int[] cratesPerHouse, int totalCrates, String filename) {
        
        // write report to file with the name in the filename variable.
        
        /* Your file should look exactly like this
        
         House 0 recycled 1 crate
         House 1 recycled 2 crates
         House 2 recycled 1 crate
         House 3 recycled 2 crates
         House 4 recycled 3 crates
         House 5 recycled 3 crates
         House 6 recycled 2 crates
         House 7 recycled 1 crate
         Total crates recycled: 15
 
        The grader is looking for this exact format.
 
        */

        // try with resources. Writing to "filename", using FileWriter wrapped inside BufferedWriter.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            // loop through the cratesPerHouse array.
            for (int houseNumber = 0 ; houseNumber < cratesPerHouse.length; houseNumber++) {
                // Each loop run, crates will equal the value of each house. Value happens to be the number of crates.
                int crates = cratesPerHouse[houseNumber];
                // if crates is 1 or not 1, write "crate" or "crates"
                if (crates == 1) {
                    writer.write("House " + houseNumber + " recycled " + crates + " crate" + "\n");
                } else {
                    writer.write("House " + houseNumber + " recycled " + crates + " crates" + "\n"); // todo modify to be in the format "House 5 recycled 3 crates"
                }
            }

            // write the final message here Total crates recycled: 15
            writer.write("Total crates recycled: " + totalCrates + "\n");

        } catch (IOException e) { // catching all IOExceptions
            System.out.println("Error writing report to file");
        }

    }
}
