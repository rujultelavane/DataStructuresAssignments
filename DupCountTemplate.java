import java.io.*;

public class DupCountTemplate {

    public static void main(String[] args) {
        // File name
        String fileName = "12.txt";  // Replace with the actual file path

        // Read the numbers into an int array
        int[] numbers = readNumbersFromFile(fileName);

        // Count the duplicate numbers
        int duplicates = countDuplicates(numbers);

        // Output the number of duplicates
        System.out.println("Number of duplicate numbers: " + duplicates);
    }

    // Method to read numbers from a file into an int array
    public static int[] readNumbersFromFile(String fileName){
        int N = Integer.parseInt(fileName.replace(".txt",""));
        int[] numbers = new int[N];
        try{
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            int i = 0;
            while ((line = br.readLine()) != null && i < N){
               numbers[i] = Integer.parseInt(line.trim());
               i++;
            }

        } catch (Exception e) { System.err.println(e); }
        return numbers;
    }

    // Method to count duplicate numbers using nested loops
    public static int countDuplicates(int[] numbers) {
        int duplicates = 0; //never bigger than maxInt
        long steps = 0; // increment steps in the INNERMOST loop as a proxy for Big O

////////////////////////////////////////////////////////////
        for(int x=0; x<numbers.length; x++)
        {
			int num=numbers[x];
			for(int y=0; y<numbers.length; y++){
				if(x!=y){
					if(num==numbers[y])
						duplicates++;
				}
				steps++;
			}
		}
////////////////////////////////////////////////////////////
        System.out.println("Completed "+steps+" iterations");
        return duplicates;
    }
}
