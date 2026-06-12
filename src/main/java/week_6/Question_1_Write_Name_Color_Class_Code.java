package week_6;

import java.io.*;

/**
 *
 Write a program that uses the buffered classes to write out
 - your name
 - your favorite color
 - this class's code (2545)

 to a new file, with one item per line.
 
 Handle any IOException in the writeToFile and printDataFromFile methods.

 Now, read in all of the data, line by line, and display it.
t
 *
 */


public class Question_1_Write_Name_Color_Class_Code {
    
    public static void main(String[] args) {
        new Question_1_Write_Name_Color_Class_Code().fileIO();
    }

    public void fileIO() {

        String filename = "data.txt";

        String name = "Carlos";  // my name
        String favoriteColor = "Red"; //My favorite color
        int classCode = 2545;

        writeToFile(filename, name, favoriteColor, classCode);

        printDataFromFile(filename);

    }


    public void writeToFile(String filename, String name, String favoriteColor, int classCode) {

        // try and do file operations
        // try with resources - the resources created will automatically be closed and work will be saved
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(name + "\n"); // Writing to file
            writer.write(favoriteColor + "\n"); // Writing to file
            writer.write(classCode + "\n"); // Needs newline to write as String

        } catch (IOException e) { // if there's an error, run this code
            System.out.println("Error writing to file." + e);
        }
        
    }


    public void printDataFromFile(String filename) {

        //try with resources. Try to read from file. Any errors, jump to catch.
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(filename))) {

            String line = bufferedReader.readLine(); // reading the first line
            while (line != null) { // loop if file contains data
                System.out.println(line); // prints every line that is read
                line = bufferedReader.readLine(); // read the next line
            }
        } catch (IOException e) { // if any errors when try to read, jump to this catch block
            System.out.println("Error reading file." + e);
        }
 
    }
}
