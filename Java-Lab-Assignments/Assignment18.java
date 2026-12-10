// Q18. Count total occurrences of a particular string in the file "Myfile.txt".
//      Uses BufferedReader and FileReader. The string is accepted from the console.
//      Run this program from the project root so that Myfile.txt can be found.
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Assignment18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string to search: ");
        String search = sc.nextLine();
        int count = 0;

        if (search.isEmpty()) {
            System.out.println("Search string cannot be empty.");
            sc.close();
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader("Myfile.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                int index = 0;
                while ((index = line.indexOf(search, index)) != -1) {
                    count++;
                    index += search.length();
                }
            }
            System.out.println("\"" + search + "\" occurs " + count + " time(s) in Myfile.txt");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        sc.close();
    }
}
