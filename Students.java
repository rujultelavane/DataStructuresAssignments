public class Students implements Comparable<Students>
{
	private String firstName, lastName;
	String[] nouns;

	public Students(String first, String last)
	{
		firstName = first;
		lastName = last;
	}
	public Students(String first, String last, String[] n)
	{
			firstName = first;
			lastName = last;
			nouns = n;
	}

	public String getFirstName()
	{
		return firstName;
	}

	public String getLastName()
	{
		return lastName;
	}

	public String[] getNouns()
	{
		return nouns;
	}

	public String toString()
	{
		return firstName  + " " + lastName + ": "+nouns[0]+", "+nouns[1]+", "+nouns[2]+"\n";
	}
	public String printName()
		{
			return firstName  + " " + lastName;
	}

	@Override
	public int compareTo(Students s)
	{
		int name = this.getLastName().compareTo(s.getLastName());

		if (name == 0){
			name = this.getFirstName().compareTo(s.getFirstName());
		}

		return name;

	}

}