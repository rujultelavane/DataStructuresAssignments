import java.util.*;
public class RTSuperList<E>
{
	private ListNode<E> root; //front
	private ListNode<E> end;
	private int size;

	public RTSuperList()
	{
		root = end = null;
		size=0;
	}

	public void add(E val)
	{
		ListNode<E> newNode = new ListNode<E>(val); //create a node with val
		size++; //size increases no matter what

		if(size==1)//special first case - root and end are new node
		{
			root = end = newNode;
			return;
		}

		//add new thing to end
		end.setNext(newNode);   //3 line swap A (last added) and B (thing adding) for end
		newNode.setPrev(end);
		end = newNode;
	}
	public void add(int index, E val)
	{
		//break initial links and reform with new node

		if(index<0 || index>size)
			throw new IndexOutOfBoundsException();

		//special case: end
		if(index == size)
		{
			add(val); //call already written method
			return;
		}

		ListNode<E> newNode = new ListNode<E>(val);


		ListNode<E> curr = root;
		for(int x=0; x<index; x++)
			curr = curr.getNext(); //curr is now node at index

		ListNode<E> prev = curr.getPrev();

		//make connections
		prev.setNext(newNode); //prev to new
		newNode.setPrev(prev); //new to prev
		newNode.setNext(curr); //new to curr
		curr.setPrev(newNode); //curr to prev

		size++;

	}

	public E remove(int index)
	{
		if(index<0 || index>=size)
			throw new IndexOutOfBoundsException();

		//special case: only one value
		if(size==1)
		{
			//clear the list
			size--;
			E val = root.getValue();
			E returnVal = val;
			root=null;
			end=null;
			return returnVal;
		}

		//special case: start
		if(index==0)
		{
			//root
			E val=root.getValue();
			root=root.getNext();
			root.setPrev(null);
			size--;
			return val;
		}

		//special case: end
		if(index==size-1)
		{
			//end
			E val = root.getValue();
			end = end.getPrev();
			end.setNext(null); //get rid of pointer bc still connected to what youre removing, still appears as the Next
							// keep the end and the last one in sync
			size--;
			return val;
		}

		ListNode<E> curr = root;	//go to index
		for(int x=0; x<index; x++)
			curr = curr.getNext();

		ListNode<E> before = curr.getPrev();	//mark before and after
		ListNode<E> after = curr.getNext();
		E returnVal = curr.getValue();

		before.setNext(after); //before cuts curr and connects to after
		after.setPrev(before);//after cuts curr and connects to before
		size--;

		return returnVal;
	}

	public void push(E val)
	{
		add(val);
	}
	public E pop()
	{
		if(size==0)
			throw new EmptyStackException();
		return remove(size-1);
	}
	public E poll()
	{
		if(size==0)
			return null;
		return remove(0);
	}
	public E stackPeek()
	{
		if(size==0)
			throw new EmptyStackException();
		return end.getValue();
	}
	public E queuePeek()
	{
		if(size==0)
			return null;
		return root.getValue();
	}
	public E get(int index)
	{
		if(index<0 || index>size-1)
			throw new ArrayIndexOutOfBoundsException();

		ListNode<E> curr=root;
		for(int x=0; x<index; x++)
		{
			curr = curr.getNext();
		}
		return curr.getValue();
	}
	public E set(int index, E val)
	{
		if(index<0 || index>size-1)
			throw new ArrayIndexOutOfBoundsException();

		ListNode<E> curr = root;
		ListNode<E> newVal = new ListNode<E>(val);
		for(int x=0; x<index; x++)
		{
			curr=curr.getNext();
		}
		E returnVal = curr.getValue();
		remove(index);
		add(index, val);
		return returnVal;
	}


	//print out something like [2, 6, 17, 8]
	public String toString()
	{
		String out = "[";

		if(size==0)
			return out += "]";

		ListNode<E> curr = root;


		while(curr!=null)
		{

			out+=curr.getValue();
			if(curr.hasNext())
				out+=", ";
			curr=curr.getNext();
		}
		out+="]";

		return out;
	}



	public static void main(String[]args){
	    RTSuperList<Integer> list = new RTSuperList<>();
		int expectedSize = 0;

		//test basic add
		for (int i = 0; i < 10; i++){
		list.add((int)(Math.random()*20));
		expectedSize++;
		}
		System.out.println(list);
		list.remove(9);
		System.out.println(list);
		//System.out.println("Size as expected = "+(list.size == expectedSize));

		/*
		// Test add at Start or End
		list.add(0,(int)(Math.random()*20));
		expectedSize++;
		list.add(list.size,(int)(Math.random()*20));
		expectedSize++;
		System.out.println("Add at ends --> Size as expected = "+( list.size == expectedSize));
		*/
		// Test Add at Random positions
		for (int i = 0; i < 10; i++){
		list.add(  (int)(Math.random()*list.size) , (int)(Math.random()*20));
		expectedSize++;
		}
		System.out.println("Add at random positions --> Size as expected = "+( list.size == expectedSize));

    }


    /*****  ListNode<E> inner class *****/ //individual node with value interested in of type E, two ListNode references
    class ListNode<E>
    {
		private E value; //outward facing thing
		private ListNode<E> prev; //pointer
		private ListNode<E> next; //pointer

		public ListNode(E val){ //detached
		this.value = val;
		prev = next = null;
	}

    // getters
    public E getValue() { return value; }
    public ListNode<E> getPrev() { return prev; } //copying reference to object
    public ListNode<E> getNext() { return next; }

    // setters (set and return previous value)
    public E setValue(E newVal){
      E oldVal = value;
      value = newVal;
      return oldVal;
    }
    public ListNode<E> setNext(ListNode<E> newNext){//return the thing that used to be there
        ListNode<E> oldNext = next;
        next = newNext;
        return oldNext;
    }
    public ListNode<E> setPrev(ListNode<E> newPrev){
        ListNode<E> oldPrev = prev;
        prev = newPrev;
        return oldPrev;
    }
    public boolean hasNext(){
      return next!=null;
    }
    public boolean hasPrev(){
      return prev!=null;
    }


  }
  /*****  END ListNode<E> inner class *****/

}
