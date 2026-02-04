import java.io.*;
import java.util.*;

public class HeliNJWeighted {
    private int[] parent; // Stores the ID of the parent for each node
    private String[] cities; // Stores the city names corresponding to the nodes
    private int[] size;     // size[i] = number of elements in subtree rooted at i
    private int groupCount; // Number of groups
    private int steps; // proxy for big O  diagnostic only

    // Load the city names and initial connections from the file
    public void loadData(String fileName){
      try{
        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        String line;

        // Load the city key (city names)
        String numCityString = reader.readLine();
        int n = Integer.parseInt(numCityString.split("=")[1]);
        groupCount = n;
        cities = new String[n];
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++){
            parent[i] = i; // Each node starts in its own "parent"
            size[i] = 1;
         }


        // Read through City Names until you reach "CONNECTIONS"
        while ((line = reader.readLine()) != null) {
            if (line.equals("CONNECTIONS")) {
                break; // Move to the connections section
            }
            String[] parts = line.split(",");
            int index = Integer.parseInt(parts[0]);
            String cityName = parts[1].trim();
            cities[index] = cityName;
      }



        // Load the connections and perform union operations
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            int p = Integer.parseInt(parts[0]);
            int q = Integer.parseInt(parts[1]);
            union(p, q);
        }

      }catch (Exception e){ System.err.println(e); }



      System.out.println("Weighted Fast Union:  Executed load in "+steps+" steps.");
      steps = 0;
      for (int i = 0; i< cities.length; i++){
          find(i);
      }
      System.out.println("Weighted Fast Union:  Ave steps per find "+(double)steps/cities.length+" steps.");

    }

    // Finds the group ID of a node p
     public int find(int p) {
         if (p < 0 || p >= parent.length)
            throw new IllegalArgumentException("index " + p + " is not between 0 and " + (parent.length-1));
         steps++; // each find will be at least one step
         while (p != parent[p]){
              steps++; // if more than one, capture here
              p = parent[p];
          }
         return p;
     }

     // Adds a connection between nodes p and q
     public void union(int p, int q) {
        int rootP = find(p);
        int rootQ = find(q);
        if (rootP == rootQ) return;

        // make smaller root point to larger one
        if (size[rootP] < size[rootQ]) {
            parent[rootP] = rootQ;
            size[rootQ] += size[rootP];
        }
        else {
            parent[rootQ] = rootP;
            size[rootP] += size[rootQ];
        }
        groupCount--;
     }

    // Returns true if nodes p and q are in the same group
    public boolean connected(int p, int q) {
        return find(p) == find(q);
    }

    // Returns the current number of groups
    public int count() {
        return groupCount;
    }

    // Returns index assosciated with the name of city (or -1 if not found)
    public int getIndex(String city){
      for (int i = 0; i < cities.length; i++)
        if (city.equalsIgnoreCase(cities[i]))
          return i;
      return -1;
    }

    // Returns City at index or throws OOB Exception
    public String getCity(int index){
      if (index < 0 || index >= cities.length)
        throw new IndexOutOfBoundsException();
      return cities[index];
    }

    public String toString(){
       String out = "";
       for (int i= 0; i < cities.length; i++){
         out += i+") "+getCity(i)+", Group --> "+find(i)+"\n";
       }
       return out;
    }
    // Main method for testing the program
    public static void main(String[] args) {
        HeliNJWeighted hnj = new HeliNJWeighted();
        hnj.loadData("HeliNJData.txt");
        hnj.loadData("HeliBigNJData.txt");
        hnj.loadData("HeliHugeNJData.txt");
        //System.out.println(hnj);
        System.out.println(hnj.count());
       // hnj.printGroups();
    }

}