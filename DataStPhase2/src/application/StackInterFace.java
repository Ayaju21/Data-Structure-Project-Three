package application;
//collection of abstract methods 

public interface StackInterFace<T> {

	public void push(T data); // adds an element to the collection

	public T pop();  // removes the last element that was added

	public T peek(); // It returns the element that is on the top of the stack without removing it

	public boolean isEmpty(); // Returns true if stack is empty

	public void clear();

}
