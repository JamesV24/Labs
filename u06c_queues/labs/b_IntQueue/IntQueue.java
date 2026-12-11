//© A+ Computer Science  -  www.apluscompsci.com
//Name -
//Date -
//Class -
//Lab  -

//ArrayList of ints
//or
//array of ints

import java.util.ArrayList;
import static java.lang.System.*;

public class IntQueue
{
	//pick your storage for the queue
	//you can use the an array or an ArrayList

	//option 1
	private int[] rayOfInts;
	private int numInts;

	//option 2
	private ArrayList<Integer> listOfInts;

	public IntQueue()
	{
	}

	public void add(int item)
	{
	}

	public int remove()
	{   
		Integer removed = poll();

    	if (removed == null) {
        	throw new NoSuchElementException();
    	}

    	return removed;
   }


	public boolean isEmpty()
	{
		return (size == 0);
	}

	public int peek()
	{
 		if (isEmpty()) {
        	return null;
		}
		return myQueue[0];
	}

	public String toString()
	{
		return "";
	}
}
