package week_6;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 
 There is a file called recycling-report-main-street.txt in the root
 directory of this project.
 
 This file contains data for a much longer street. Again, the house numbers correspond to array or ArrayList indexes.
 Read it into your program, analyze the data, and then display the numbers of the house(s) that recycled the most crates
 
 Make sure you use try-catch blocks for IOException.
 
 */

public class Question_3_Read_Recycling_Report {
    
    
    public static void main(String[] args) {
        new Question_3_Read_Recycling_Report().recyclingReport();
    }
    
    public void recyclingReport(){
        
        // Read the file into your program
        String filename = "recycling-report-main-street.txt";
    
        List<String> lines = readLinesFromRecyclingDataFile(filename);
        List<Integer> crateQuantities = extractCrateQuantityData(lines);
        int max = calculateMax(crateQuantities);
        List<Integer> housesWithMax = copyIndexesToNewList(crateQuantities, max);
    
        System.out.println("The maximum number of crates is " + max);
        System.out.println("The houses with this max number of crates is " + housesWithMax);
    }
    
    
    public List<String> readLinesFromRecyclingDataFile(String filename) {
        // Read the lines of the file, given by filename, into an ArrayList.
        // Don't modify the lines. Each element in the ArrayList is one line from the file.
        // Return the ArrayList.
        // Add exception handling to this method. Print an error message and return null if an exception is thrown.

        // new ArrayList that will store each line as a String element
        List<String> linesArrayList = new ArrayList<>();

        // try with resources
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(filename))) {

            // read first line
            String line = bufferedReader.readLine();

            // if file has data, run loop
            while (line != null) {
                linesArrayList.add(line); // adding line to linesArrayList
                line = bufferedReader.readLine(); // read next line
//                System.out.println(line); //Testing
            }

            // run catch block if any exceptions occur
        } catch (IOException e) {
            System.out.println("Something went wrong while reading file " + filename);
            System.out.println(e.getMessage());
            return null; // return null if any errors occur
        }
//        System.out.println(linesArrayList); //Testing

        // new linesArrayList to main method
       return linesArrayList;
    }
    
    
    public List<Integer> extractCrateQuantityData(List<String> lines) {
        // Extract the number of crates from each String,
        // convert to an integer, and save each integer in a new ArrayList

        // New arrayList that will store the crate quantities for all houses
        List<Integer> crateQuantities = new ArrayList<>();

        // loops through each element in lines ArrayList. Each element is a string.
        for (int str = 0; str < lines.size(); str++) {
            // Extract one line String element at a time
            String line = lines.get(str);
            // Using .split method to separate each word or number by space value.
            // Storing each word or number in wordsOrNumbers String array [].
            String[] wordsOrNumbers = line.split(" ");
            // new int variable will store the value of the third element in the wordsOrNumbers array
            // third element happens to be the number of crates for each house
            int quantity = Integer.parseInt(wordsOrNumbers[3]);
            // adding value to crateQuantities ArrayList.
            crateQuantities.add(quantity);
        }
//        System.out.println(crateQuantities); //Testing
        
        return crateQuantities;
    }
    
    
    public int calculateMax(List<Integer> crates) {
    
        // Calculate the largest value in the crates ArrayList, and return it
        // Example: if the ArrayList contains [ 9, 3, 2, 5, 9, 0 ], you should return 9.
        
        // Make this method general, so it works for any set of numbers.
        // If the ArrayList contains [-9, -4, -2, -10] this function should return -2.


        /*Using Collections class to get the max (highest value) of crates array*/
        return Collections.max(crates);
    }
    
    
    public List<Integer> copyIndexesToNewList(List<Integer> quantities, int value) {
        
        // This should be a generic method to write all of the indexes of an ArrayList
        // where the element holds a certain value; into a new ArrayList.
        // Example: if the ArrayList contains [ 9, 3, 2, 5, 3, 0 ] and value is 3
        // The value, 3, is found at index 1 and 4.
        // So create and return a new ArrayList that contains [ 1, 4 ]

        // Storing indexes that have same values
        List<Integer> indexWithSameValues = new ArrayList<>();

        for ( int i = 0; i < quantities.size(); i++ ) {
            // if value of index(i) equals the value "value"...
            if (quantities.get(i) == value) {
                // ... do this, add that index to ArrayList
                indexWithSameValues.add(i);
            }
        }

//        System.out.println(indexWithSameValues); //Testing
        
        return indexWithSameValues;
    }
    
}