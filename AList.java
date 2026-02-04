public class AList
{
	public static final int INITIAL_CAPACITY = 4;
	private String[] list;	// hold underlying values
	private int size;

	public AList()
	{
		list=new String[INITIAL_CAPACITY];
		size = 0;
	}
	public void add(String s)
	{
		if(size < list.length)	//O(1)
		{
			list[size] = s;
			size++;
		}
		else
		{
			System.out.println("RESIZING");		//O(n)
			String[] newList = new String[(int)(list.length*1.5)]; //inc length by 50% more time efficient
			for(int x=0; x<list.length; x++)
				newList[x] = list[x];
			list = newList;
			list[size] = s;
			size++;
		}

	}
	//sample format --> [a, b, c, d, e]
	public String toString()
	{
		String str="[";
		for(int x=0; x<list.length; x++){
			if(list[x]!=null){
				str+=list[x];
				if(x<list.length-1 && list[x+1]!=null)
					str+=", ";
			}
		}
		str+="]";
		return str;
	}
	public int size()
	{
		int size=0;
		for(int x=0; x<list.length; x++)
		{
			if(list[x]!=null)
				size++;
		}
		return size;
	}

	public static void main(String[] main)
	{
		AList al = new AList();
		System.out.println(al);
		al.add("apple");
		al.add("banana");
		al.add("cherry");
		System.out.println(al);
		al.add("durian");
		al.add("elderberry");
		System.out.println(al);

	}
}