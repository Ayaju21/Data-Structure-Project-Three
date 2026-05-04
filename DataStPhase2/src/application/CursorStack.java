package application;
// Implementation of a stack using a cursor array

public class CursorStack<T> implements StackInterFace<T> {

	// Cursor array to store the stack elements, 1000 >> it is assumed to indicate the size of the array.
	CursorArray<T> car = new CursorArray<T>(1000);

	// ID of the list representing the stack
	int l = car.createList();


	@Override
	public void push(T data) { //Insert element at the head "Top" of the list

		if ( !car.insertAtHead(data , l) ) {
			System.out.println("Error Satck Overflow!");
		}
	}

	@Override
	public T pop() { // Remove the element at the head "Top" of the list

		return car.deleteFirst(l);
	}

	@Override
	public T peek() { // Return the element at the head "Top" of the list without removing it
		
		return car.getFirst(l);
	}

	@Override 
	public boolean isEmpty() { //Return true if the list is empty

		return car.isEmpty(l);
	}

	@Override
	public void clear() {   // Remove all elements from the list
		
		while ( true ) {
			if ( car.isEmpty(l) ) {
				break;
			} else {
				car.deleteFirst(l);
			}
		}
	}

}


