//Rujul Telavane
public class HashKeeper<E>
{
    private Object[] table;
    private int size;
    private double loadFactor;
    private static final Object TOMB_STONE = new Object();

    public HashKeeper(int capacity) {
        table = new Object[capacity];
        size=0;
        loadFactor = 0.75;
    }
    public void add(E val) {
        if(val==null)
            throw new IllegalArgumentException("cannot add a null");
        if(size >= table.length*loadFactor)	//at peak capacity
            rehash();

        int index = linearProbeForAdd(table, val);

        if (index == -1) { //duplicate value dont add
            return;
        }

        table[index] = val;
        size++;
    }
    public int hash(E val) {
        return Math.abs(val.hashCode())%table.length;
    }
    public boolean contains(E val){
        if(linearProbeForVal(val) > -1)
            return true;
        return false;
    }
    private int linearProbeForVal(E val) {
        for(int x=0; x< table.length; x++) {
            if(table[x] != null && table[x].equals(val))
                return x;
        }
        return -1;
    }
    public boolean remove (E val){
        if(val==null)
            throw new IllegalArgumentException("cannot remove a null");
        int index = linearProbeForVal(val);
        if(contains(val)) {
            table[index] = TOMB_STONE;
            size--;
            return true;
        }
        return false;
    }
    public int size(){  return size;}
    public void printBuckets(){
        StringBuilder sb = new StringBuilder("[");
        for(int x=0; x<table.length; x++) //loop and append all non null elements
        {
            if(table[x] == null)
                sb.append("___");
            else if(table[x].equals(TOMB_STONE))
                sb.append("#");
            else sb.append(table[x]);
            if(x != table.length-1)
                    sb.append(", ");
        }
        sb.append("]");
        System.out.println(sb.toString());
    }
    private int linearProbeForAdd(Object[] table, E val) {
        int index = hashToIndex(val, table.length); //regular default spot

        int firstTombIndex=-1;

        while (table[index] != null) {
            if (table[index].equals(val))
                return -1; //duplicate found

            if (table[index]==TOMB_STONE && firstTombIndex==-1)
                firstTombIndex=index; //tombstone spot can be filled so exit the loop

            index++; //index = (index + 1) % table.length; //go to next index, mod makes last go to first

            if (index == table.length)
                index=0;

        }
        return firstTombIndex>-1 ? firstTombIndex:index;
    }
    private int hashToIndex(E val, int len) {
        return Math.abs(val.hashCode()%len);
    }
    public void rehash() {
        Object[] newTable = new Object[table.length*2];

        for (Object o : table) {
            if (o != null && !o.equals(TOMB_STONE)) {
                E val = (E) o;
                int newIndex = linearProbeForAdd(newTable, val);
                newTable[newIndex] = val;
            }
        }
        table = newTable;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        boolean first = true; // Keeps track of whether this is the first valid element
        for (Object o : table) {
            if (o != null && !o.equals(TOMB_STONE)) {
                if (!first) {
                    sb.append(", "); //add the commas before the element unless its the first element
                }
                sb.append(o);
                first = false;
            }
        }
        sb.append("]");
        return sb.toString();
    }
    public static void main(String[]args){  // UNIT TEST
        /*HashKeeper<String> hk = new HashKeeper<>(4);
	    hk.add("Larry");
	    hk.add("Moe");
	    hk.add("Curly");
        //hk.add("Joe");
        hk.printBuckets();
        hk.add("Bob");
        hk.printBuckets();*/
        /*System.out.println("Contains Larry: "+ hk.contains("Larry"));
        System.out.println("Contains Jim: "+ hk.contains("Jim"));
        System.out.println("Removed Larry: " + hk.remove("Larry"));
        hk.printBuckets();
        System.out.println(hk);*/

        System.out.println("\nTEST SET 1 -> A few insertions, contains, remove \n-----------------------------");
        HashKeeper<String> hk = new HashKeeper<>(4);  // <-- Make this number large before you have a rehash
        hk.add("Apple");
        hk.add("Banana");
        System.out.println(hk);
        hk.add("Apple");
        System.out.println(hk);
        hk.add("Orange");
        hk.add("Pear");
        System.out.println(hk);
        hk.printBuckets();
        System.out.println("Contains 'Apple' --> "+hk.contains("Apple")); // true
        System.out.println("Contains 'Peach' --> "+hk.contains("Peach")); // false
        hk.remove("Apple");
        System.out.println("Removed 'Apple' ->"+hk);  //remove something that is there
        hk.remove("Grape");
        System.out.println("Removed 'Grape' ->"+hk);  // remove something that is NOT there


        System.out.println("\nTEST SET 2 -> Many Insertions\n-----------------------------");
        HashKeeper<String> hk2 = new HashKeeper<>(4);
        int i = 26;
        for (char c = 'A'; c <= 'Z'; c++){
            hk2.add(""+c+i);
            i--;

        }
        System.out.println(hk2);
        hk2.printBuckets();
        hk2.remove("D23");
        System.out.println(hk2);

    }

}
