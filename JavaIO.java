import java.io.*;
public class JavaIO
{
	public JavaIO()
	{
		load("Names.txt");
	}
	public void load(String fileName)
	{
		try
		{
			BufferedReader br = new BufferedReader(new FileReader(fileName));
			String line="";
			int num=0;
			int[] nums=new int[10];

			while((line=br.readLine()) != null)
			{
				/*num=line.length();
				if(num%2==0)
					System.out.println(line+" is even tempered");
				else System.out.println(line+" is a bit odd");*/

				num=Integer.parseInt(line);

			}
		}
		catch(IOException io){
			System.err.println("File Error: "+io);
		}
	}

	public static void main(String[] args)
	{
		JavaIO app=new JavaIO();
	}
}