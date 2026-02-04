import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PiAnalysisRT { //What is the last 3 digit combination to occur in pi.txt and at what index does it start?

    public PiAnalysisRT()
    {//go through and add 3 digit clusters to hashkeeper
        String pi = load("pi.txt");
        System.out.println(pi);

        HashKeeper<String> hk=new HashKeeper<>(20);

        for(int x=0; x<=pi.length()-3; x++)
        {
            String sequence = pi.substring(x, x+3);

            if(!hk.contains(sequence))
                hk.add(sequence);
        }
        System.out.println(hk);
    }

    public String load(String fileName){
        try{
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            StringBuilder sb = new StringBuilder();
            String line= "";
            int index=0;
            while((line=br.readLine())!= null)
            {
                for (char c : line.toCharArray()) { //turn the line string into an array of chars
                    if (c>='0' && c<='9') { //a digit 0-9
                        sb.append(c);
                    }
                }
            }
            return sb.toString();
        }
        catch (IOException io){
            System.err.println("File Error: "+io);
        }
        return null;

    }
    public static void main(String[] args) {
        PiAnalysisRT app = new PiAnalysisRT();
    }
}
