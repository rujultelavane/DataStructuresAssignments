import java.io.*;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Scanner;

public class RoommateFinder
{
	ArrayList<Students> students=new ArrayList<Students>();
	int rand;
	public RoommateFinder()
	{
		load("4A_StudentInfo.csv");
		Collections.sort(students);
		Scanner scan = new Scanner(System.in);
		System.out.println("Hello and welcome to Roommate Finder! Please select an option.\n(1) Generate a random student\n(2) Generate a random group\n(3) Find people with the same nouns");
		int choice=scan.nextInt();
		if(choice == 1)
			System.out.println("The randomly generated student is "+generateStudent().printName()+"!");
		if(choice==3)
		{
			System.out.println(comparingNouns());
		}
		if(choice==2)
		{
			System.out.print("How many people in a group? ");
			choice=scan.nextInt();
			System.out.println(groupMaker1(choice));

		}

	}
	public void load(String fileName)
	{

		try{
			BufferedReader br = new BufferedReader(new FileReader(fileName));
			String line="";


			while((line=br.readLine()) != null)
			{
				String[] result=line.split(",");
				String[] nouns={(String)result[3], (String)result[4], (String)result[5]};
				students.add(new Students(result[1], result[2], nouns));
			}
		}catch(IOException io){
				System.err.println("File Error: "+io);
		}
	}
	public String comparingNouns()
	{

		boolean matched=false;
		Students thisN=generateStudent();
		String[] n= thisN.getNouns();
		do{
			Students other = generateStudent();
			while(thisN.getLastName().equals(other.getLastName()))
				other=generateStudent();
			String[] others = other.getNouns();
			for(int x=0; x<3; x++)
			{
				for(int y=0; y<3; y++)
				{
					if(n[x].equals(others[y]))
					{
						matched=true;
						return thisN.printName()+" and "+other.printName()+" have a noun in common! They would be great roommates!\n";
					}
				}
			}
		}while(matched==false);

		return "Since "+thisN.printName()+" does not have any nouns in common, "+generateStudent().printName()+" is your roommate!\n";

	}
	public Students generateStudent()
	{
		return students.get(random());

	}
	public int random()
	{
		rand= (int)(Math.random()*students.size()-1);
		return rand;
	}

	public String groupMaker1(int numOfPpl)
	{
		Students stu;
		String output="";
		int groups = students.size()/numOfPpl; //students.size=23 //numofppl=5
		for(int x=0; x<groups; x++)
		{
			for(int y=0; y<numOfPpl; y++)
			{
				stu = generateStudent();

				output+=stu.printName()+"\n";
				students.remove(rand);
			}
			output+="\n";
		}
		for(int x=0; x<students.size(); x++)
		{
			output+="\n"+students.get(x).printName();
		}

		return output;
	}
	public static void main(String[] args)
	{
		RoommateFinder app=new RoommateFinder();
	}
}