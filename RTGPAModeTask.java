import java.io.BufferedReader;
public class RTGPAModeTask
{
	public RTGPAModeTask()
	{
	}
	public void load(String fileName)
	{
		try
		{
			BufferedReader br = new BufferedReader(new FileReader(fileName));
			String line="";
			String[] grades=new String[8];
		}
		catch(IOException io){
			System.err.println("File Error: "+io);
		}
	}
	public static void main(String[] args)
	{
		RTGPAModeTask app=new RTGPAModeTask();
	}
}