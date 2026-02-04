import java.io.*;
import java.util.*;

public class RTHeliNJFastUnion
{
	private int[] parent; //thing it was connected to //stores group ID for each node
	private int groupCount; //number of groups
	private String[] cities; //stores city names corresponding to the nodes
	private int steps; //proxy for bigO diagnostic

	//Big O(n^2) ((( or O(Mn) ))
	public void loadData(String fileName)
	{
		try
		{
			BufferedReader br = new BufferedReader(new FileReader(fileName));
			steps=0;
			String line="";

			String numCityString = br.readLine();
			int size=Integer.parseInt(numCityString.split("=")[1]);
			parent = new int[size];
			groupCount = size;
			cities = new String[size];
			for(int x=0; x<size; x++)
			{
				parent[x]=x;
			}

			for(int x=0; x<size; x++)
			{
				parent[x]=x; //each node starts in its own group
			}
			while((line=br.readLine()) != null)
			{
				if(line.equals("CONNECTIONS"))
					break; //move to the connections section [another loop]
					//otherwise read city data to update cities array

				String[] parts=line.split(","); //give cities their names
				int index=Integer.parseInt(parts[0]);
				String cityName = parts[1].trim();
				cities[index] = cityName;

			}
			while((line=br.readLine()) != null) //load connections
			{
				String[] parts=line.split(",");
				int p=Integer.parseInt(parts[0]);
				int q = Integer.parseInt(parts[1]);
				union(p, q); //calls method with O(n), calls it n or M(# of connections) times
			}
		}catch(IOException io){
			System.out.println("Fast Find: Executed load n "+steps+" steps.");
		}
	}

	//Big O(1)
	public int find(int x){//fast find implementation
		steps++;

		//trace through parents until the parent==child
		int num=-1;				//x=5
		while(x != parent[x]) //5 != 4
		{
			num = parent[x]; //num = 4
			find(num);
		}
		return num;
	}

	//Big O(n)
	public void union(int p, int q)
	{
		int groupP = find(p);
		int groupQ = find(q); //group identities

		if(groupP == groupQ)
			return;

		parent[groupQ] = groupP; //set thing at groupq to look back to whatever groupp's in

		groupCount--; //dec # of groups after union
	}

	public boolean connected(int p, int q)
	{
		return (find(p) == find(q));
	}

	public String getCity(int index)
	{
		if(index<0 || index>cities.length-1)
			throw new IndexOutOfBoundsException();
		return cities[index];
	}

	public int getIndex(String city)
	{

		for(int x=0; x<cities.length; x++)
		{
			if(cities[x].equals(city))
				return x;
		}
		return -1;
	}

	public int count()
	{
		return groupCount;
	}

	public void printGroups()
	{
		/*String[] groupsMap = new String[group.length];
		for(int x=0; x<groupsMap.length;x++)
			groupsMap[x]="";
		for(int x=0; x<group.length; x++){
			int groupID = group[x];
			groupsMap[groupID]+=getCity(x)+", ";
		}

		for(int x=0; x<groupsMap.length; x++)
		{
			if(groupsMap[x]!=null && groupsMap[x].length()>0)
				System.out.println("Group "+x+") -> "+groupsMap[x].substring(0,groupsMap[x].length()-2));
		}*/

	}

	public String toString()
	{
		String out = "";
		for(int x=0; x<cities.length; x++)
			out+="City ["+getCity(x)+"] Group --> "+find(x)+"\n";
		return out;
	}

	public static void main(String[] args)
	{
		RTHeliNJFastUnion hnj=new RTHeliNJFastUnion();
		hnj.loadData("HeliNJData.txt");
		System.out.println("Fast Find: Executed load in "+hnj.steps+" steps."); //10 items 6 connections = 60 steps
		//1System.out.println(hnj);
		System.out.println("connected 0 and 1 "+hnj.connected(0,1));
		System.out.println("get city at index 0: "+hnj.getCity(0));
		System.out.println("get index for city cape may: "+hnj.getIndex("Cape May"));
		System.out.println("number of groups: "+hnj.count());
		hnj.printGroups();
	}
}