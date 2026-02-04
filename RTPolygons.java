import java.io.*;
import java.util.*;

/*public class Polygon{
	ArrayList<int> sides = new ArrayList<int>();
	ArrayList<int> angles = new ArrayList<angles>();
	public Polygon(ArrayList<int> s, ArrayList<int> a)
	{
		sides=s;
		angles=a;
	}
	public ArrayList<int> getSides(){	return sides;	}
	public ArrayList<int> getAngles(){	return angles;	}
}*/
public class RTPolygons
{
	public RTPolygons()
	{
		try
		{
			BufferedReader br=new BufferedReader(new FileReader("polygons.txt"));
			String line="";
            while((line=br.readLine()) != null)
            {
				int index=-1;
				String[] result = line.split(",");
				for(int x=0; x<result.length; x++)
				{
					System.out.print(x+" = "+result[x]+"\t");
					if(result[x].indexOf("|") != -1) //if its at that index
					{
						index=x;
					}
					System.out.println("index = "+index);
				}
				ArrayList<Integer> sides = new ArrayList<Integer>();
				for(int x=0; x<index+1; x++)
				{
					String num = result[x];
					String thing;
					if(x==index){
						thing = num.substring(0, num.indexOf("|"));
						sides.add(Integer.parseInt(thing));
					}

					else sides.add(Integer.parseInt(num));
					System.out.print(sides.get(x)+" ");
				}
				System.out.println("\n");
				ArrayList<Integer> angles = new ArrayList<Integer>();
				for(int x=index; x<result.length; x++)
				{
					String num = result[x];

					if(x==index){
						String thingg = num.substring(num.indexOf("|")+1);
						angles.add(Integer.parseInt(thingg));
					}
					else angles.add(Integer.parseInt(num));

				}
				for(int x=0; x<angles.size(); x++){	System.out.print(angles.get(x)+" ");	}
			}
		}catch(IOException io){
			System.err.println("File Error: "+io);
		}
	}
	public static void main(String[] args)
	{
		RTPolygons app=new RTPolygons();
	}
}











