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

        // TODO write the three pieces of information to the file given by filename.
        // TODO Add try-catch blocks to this method. This method should NOT declare that it
        //  throws IOException or any other exceptions.


        // try and do file operations
        // try with resources - the resources created will automatically be closed and work will be saved
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(name + "\n");
            writer.write(favoriteColor + "\n");
            writer.write(classCode + "\n");

        } catch (IOException e) { // if there's an error, run this code
            System.out.println("Error writing to file." + e);
        }
        
    }


    public void printDataFromFile(String filename) {

        // TODO read in the data from the file, and print it.
        // TODO Add try-catch blocks to this method.
        //  This method should NOT declare that it throws IOException or any other exceptions.

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(filename))) {

            String line = bufferedReader.readLine();
            while (line != null) {
                System.out.println(line);
                line = bufferedReader.readLine();
            }
        } catch (IOException e) {
            System.out.println("Error reading file." + e);
        }
 
    }
}
