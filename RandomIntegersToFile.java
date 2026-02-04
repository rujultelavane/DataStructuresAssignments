import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class RandomIntegersToFile {


    public static final int MIN = -10;
    public static final int MAX = 10;

    public static void main(String[] args) {
        // Example usage: Write 12 random integers to a file named 12.txt
        int N = 20; // You can change this value to any positive integer
        writeRandomIntegersToFile(N);
    }

    public static void writeRandomIntegersToFile(int N) {
        // Create a file name based on N
        String fileName = N + ".txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            // Write N random integers to the file
            for (int i = 0; i < N; i++) {
                // Generate a random integer between -1000000 and 1000000 using Math.random()
                int randomNumber = (int) (Math.random() * (MAX-MIN+1)) + MIN; // range from -1000000 to 1000000
                writer.write(Integer.toString(randomNumber));
                if (i < N-1)
                  writer.newLine();  // Add a new line after each integer
            }
            writer.close();
            System.out.println("Successfully wrote " + N + " random integers to " + fileName);
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());
        }

    }


}
