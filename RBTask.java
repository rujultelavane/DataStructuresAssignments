import java.io.*;
public class RBTask{

	public static void main(String[]args){

		int[] ageCt = new int[51]; //max age 50
		int[] ydCt = new int[51];
		int[] avgYds = new int[51];

		try{

		BufferedReader br = new BufferedReader(new FileReader("RB_stats.csv"));
			String line="";
			br.readLine(); //clears the first line

			while((line=br.readLine())!= null) // if line not null, store as String
			{
				String[] data = line.split(",");
				int age = Integer.parseInt(data[3]);
				ageCt[age]++;

				int yds = Integer.parseInt(data[8]);
				ydCt[age] += yds;

				avgYds[age] = ydCt[age]/ageCt[age];
			}

		}
		catch (IOException io){
			System.err.println("File Error: "+io);
		}

		int max = 0;

		for (int i = 0; i < ageCt.length; i++){

			if (ageCt[i] == 0){
				System.out.println("Age = " + i + ", Count = " + ageCt[i] + ", Total yards = " + ydCt[i] + ", Average yards per person = 0");
			}

			else {
				System.out.println("Age = " + i + ", Count = " + ageCt[i] + ", Total yards = " + ydCt[i] + ", Average yards per person = " + (ydCt[i]/ageCt[i]));

				if (avgYds[i] > avgYds[max]){
					max = i;
				}

			}

		}

		System.out.println("\n\nRunning backs peak at age " + max + " where they run on average " + avgYds[max] + " yards per season.\n");





	}
}