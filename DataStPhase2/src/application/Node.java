package application;

public class Node<T> {

	T data;
	int next;

	public Node(T data , int next) {
		this.data = data;
		this.next = next;
	}


	@Override
	public String toString() {
		return "[" + data + " , " + next + "]";
	}

}
