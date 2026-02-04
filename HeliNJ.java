import java.io.*;
import java.util.*;

public class HeliNJ
{
	private int[] group; //stores group ID for each node
	private int groupCount; //number of groups
	private String[] cities; //stores city names corresponding to the nodes

	//Big O(n^2) ((( or O(Mn) ))
	public void loadData(String fileName)
	{
		try
		{
			BufferedReader br = new BufferedReader(new FileReader(fileName));
			String line="";

			String numCityString = br.readLine();
			int size=Integer.parseInt(numCityString.split("=")[1]);
			group = new int[size];
			groupCount = size;
			cities = new String[size];

			for(int x=0; x<size; x++)
			{
				group[x]=x; //each node starts in its own group
			}
			while((line=br.readLine()) != null)
			{
				if(line.equals("CONNECTIONS"))
					break; //move to the connections section [another loop]
					//otherwise read city data to update cities array

				String[] parts=line.split(",");
				int index=Integer.parseInt(parts[0]);
				String cityName = parts[1].trim();
				cities[index] = cityName;

			}
			while((line=br.readLine()) != null)
			{
				String[] parts=line.split(",");
				int p=Integer.parseInt(parts[0]);
				int q = Integer.parseInt(parts[1]);
				union(p, q); //calls method with O(n), calls it n or M(# of connections) times
			}
		}catch(IOException io){
			System.err.println("File Error: "+io);
		}
	}

	//Big O(1)
	public int find(int x){//fast find implementation
		return group[x];
	}

	//Big O(n)
	public void union(int a, int b)
	{
		int groupA = find(a);
		int groupB = find(b); //group identities

		//dont need to do anything if in the same group alr
		if(groupA == groupB)	return;

		for(int x=0; x<group.length; x++)
		{
			if(find(x) == groupB) //if it was in group B, change to A
				group[x] = groupA;
		}
		groupCount--;
	}

	public String toString()
	{
		String out = "";
		for(int x=0; x<cities.length; x++)
			out+="City ["+x+"] Group --> "+group[x]+"\n";
		return out;
	}

	public static void main(String[] args)
	{
		HeliNJ hnj=new HeliNJ();
		hnj.loadData("HeliNJData.txt");
		System.out.println(hnj);
	}
}