
public class DLinkedList {

	class Node{
		
		Node prev;
		int data;
		Node next;
		
		Node(int data){
			this.data = data;
		}
	}
	
	static Node head = null;
	       Node tail = null;
	
	void addnode(int data) {
		Node newNode = new Node(data);
		if(head == null) 
			head = newNode;
		else {
			tail.next = newNode;
			newNode.prev = tail;
		}	
			tail = newNode;	
	}
	
	void displayReverse(){
		
		Node temp;
		
		temp = tail;
		while(temp!=null) {
			System.out.println(temp.data+" ");
			temp = temp.prev;
		}
	}
	
	
	public static void main(String [] args) {
		
		DLinkedList list = new DLinkedList();
		
		list.addnode(1);
		list.addnode(2);
		list.addnode(3);
		list.addnode(4);
		list.displayReverse();
	}
	
	
}
