/*
 * This class file will represent a person attending the Event
 * Consider the company or organizxation they belong to
 * Consider Name, Table, Seat Number and other data that may be populated
 * during the data load itself, or during the method that places people at their
 * seats.
 */

// Attendee.java Date: __________________
// @Author ___________________________

import java.io.File; // Import the File class
import java.io.FileNotFoundException; // Import this class to handle errors
import java.util.Scanner; // Import the Scanner class to read text files

public class Attendee()
{
    private int index;
    private String nameLast;
    private String nameFirst;
    private String company;
    private int indexCompany

    public Attendee(String import)
    {
        String[] arr = import.split(",");

        index = Integer.parseInt(arr[0])
        nameLast = arr[1];
        nameFirst = arr[2];
        int tempCompany = Integer.parseInt(arr[3]);

        File myObj = new File("companies.csv");

        // try-with-resources: Scanner will be closed automatically
        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                String[] arr2 = import.split(",");
                if (Integer.parseInt(arr2[0]).equals(tempCompany))
                {
                    company = arr2[1];
                    indexCompany = Integer.parseInt(arr2[0]);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    String toString()
    {
        return (index + ". " nameFirst + " " + nameLast + "\nCompany: " + company);
    }
}