import java.io.*;
import java.math.BigInteger;
import java.util.*;
public class RTLucasTask
{
    BigInteger sum = BigInteger.ZERO;
    ArrayList<BigInteger> lucas = new ArrayList<BigInteger>();
    public RTLucasTask()
    {
        load("lucas.txt");
    }
    public void load(String fileName)
    {
        try
        {
            BufferedReader br=new BufferedReader(new FileReader(fileName));
            String line="";
            while((line=br.readLine()) != null) {
                lucas.clear();
                int index = Integer.parseInt(line);
                System.out.println("n: "+index);

                index++;
                lucas.add(BigInteger.valueOf(2)); //first two are special cases
                lucas.add(BigInteger.valueOf(1));

                System.out.print("lucas sequence: ");
                if(index<2){
                    for(int x=0; x<index; x++)
                        System.out.print(lucas.get(x)+" "); //printing - already filled
                }
                else{
                    for(int x=2; x<index; x++) { //filling ArrayList
                        BigInteger num = BigInteger.ZERO;
                        num = lucas.get(x-2);
                        num = num.add(lucas.get(x-1));
                        lucas.add(num);
                    }
                    for(int x=0; x<lucas.size(); x++) //printing
                        System.out.print(lucas.get(x)+" ");
                }
                System.out.println("\nnth term: "+lucas.get(index-1)+"\n");
            }

        }catch(IOException io){
            System.err.println("File Error: "+io);
        }

    }
    public static void main(String[] args)
    {
        RTLucasTask app=new RTLucasTask();
    }
}