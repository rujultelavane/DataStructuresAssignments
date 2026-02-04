import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class DuplicateCounter {

    public static int[] readIntegersFromFile(int N) {
        String fileName = N + ".txt";
        int[] numbers = new int[N];

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            int index = 0;

            while ((line = reader.readLine()) != null && index < N) {
                numbers[index++] = Integer.parseInt(line);
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }

        return numbers;
    }

    public static int countDuplicates1(int[] numbers) {		//bigO = N^2 (doubling the size quadruples the time)
        int duplicateCount = 0;
        long steps = 0;

        // Iterate over the array and compare each element with every subsequent element
        long start = System.currentTimeMillis();
        for (int i = 0; i < numbers.length; i++) {
					boolean dup = false;
					for (int j = 0; j < numbers.length; j++) {
						steps++;
						if (i != j && numbers[i] == numbers[j]) {
								dup = true;
						}
					}
					if (dup) duplicateCount++;
        }
        long time = System.currentTimeMillis() - start;
				System.out.println("countDuplicates1\nExecuted "+steps+" steps and "+time+" ms.");
        return duplicateCount;
    }


		public static int countDuplicates2(int[] numbers) {		//bigO = NlogN (merge sort is fast)
        int duplicates = 0;
        long steps = 0;


				long start = System.currentTimeMillis();

				Arrays.sort(numbers);
				steps=(numbers.length * (int)Math.ceil((Math.log(numbers.length) / Math.log(2))));
				boolean streak = false;
				for(int i = 0; i < numbers.length-1; i++){
					if(numbers[i] == numbers[i+1]){		//isnt in the bigO count bc lower degree (N)
						if (!streak)
							duplicates++;
						duplicates++;
						streak = true;
					}
					else
						streak = false;
				}

				// Both algorithms are working
        long time = System.currentTimeMillis() - start;
				System.out.println("\ncountDuplicates2\nExecuted "+steps+" steps and "+time+" ms.");
        return duplicates;
    }



		public static int countDuplicates3(int[] numbers) {		//bigO = N
				int duplicates = 0;								//technique = frequency array
				long steps = 0;									//efficient but memory wasting (8MB)
				long start = System.currentTimeMillis();
				int counts[] = new int[2000001];			//2mil1 bc -1mil to 1mil, including 0

				for (int i = 0; i < numbers.length; i++) {
					steps++;
					counts[numbers[i] + 1000000]++;			//adjust negative nums to positive index
					if (counts[numbers[i] + 1000000] == 2) duplicates += 2;
					if (counts[numbers[i] + 1000000] > 2) duplicates++;
				}
				long time = System.currentTimeMillis() - start;
				System.out.println("\ncountDuplicates3\nExecuted "+steps+" steps and "+time+" ms.");
				return duplicates;
			}




			public static void main(String[] args) {
					int N = 60000; // Replace this with the actual N value as needed

					while (N <=240000){
						System.out.println("\nRUNNING WITH "+N+" INTEGERS");
						// Read numbers from the file
						int[] numbers = readIntegersFromFile(N);

						// Count duplicates
						int count1 = countDuplicates1(numbers);
						System.out.println("Number of duplicate values: " + count1);

						// Read numbers from the file
						numbers = readIntegersFromFile(N);

						// Count duplicates
						int count2 = countDuplicates2(numbers);
						System.out.println("Number of duplicate values: " + count2);

						// Read numbers from the file
						numbers = readIntegersFromFile(N);

						// Count duplicates
						int count3 = countDuplicates3(numbers);
						System.out.println("Number of duplicate values: " + count3);

						N *= 2;
				}

			}
		}