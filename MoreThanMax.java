public class MoreThanMax{

	public static void main(String[] args) {
	    int max = Integer.MAX_VALUE;
	    int min = Integer.MIN_VALUE;

	    System.out.println("\nMin\t\tMax");
	    System.out.println(min+"\t "+max);

	    System.out.println("\nMin-1\t\tMax+1");
	    System.out.println((min-1)+"\t"+(max+1)+"\n");

		//Example calls to safeAdd
		//System.out.println(safeAdd(15627 ,425426));
		//System.out.println(safeAdd(Integer.MAX_VALUE - 8 , 8));
	    //System.out.println(safeAdd(Integer.MIN_VALUE + 2, -2));
	    //System.out.println(safeAdd(Integer.MAX_VALUE - 10, 30));
	    //System.out.println(safeAdd(Integer.MIN_VALUE + 10, -30));

  }

  public static int safeAdd(int a, int b){
		// check to see that adding does not go over max or under min
		// if it doesn't work throw a new ArithmeticException()
		// otherwise return the sum

		/*long aLong = Long.valueOf(a);
		long bLong = Long.valueOf(b);
		int sum=aLong+bLong;
		if(sum>Integer.MAX_VALUE || sum<Integer.MIN_VALUE)
			throw new ArithmeticException();
		else return a+b;*/

		if(a>0 && b>0 && (Integer.MAX_VALUE - a < b)) //check if both are positive -- reverse for negative
			throw new ArithmeticException();
		if(a<0 && b<0 && (Integer.MIN_VALUE - a > b))
			throw new ArithmeticException();
		return a+b;
 }



}