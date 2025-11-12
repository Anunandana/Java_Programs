
public class RemoveDuplicates {

	class Node{
		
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
		else
			tail.next = newNode;
		tail = newNode;
	}
	
	void display() {
		if(head == null) {
			System.out.println("Empty");
			return;
		}
		
		Node temp = head;
		
		while(temp!=null) {
			System.out.print(temp.data+" ");
			temp = temp.next;
		}
		
		System.out.println();
	}
	
	void removeduplicates() {
		
		Node current = head.next;
		Node prev = head;
		
		while(current.next != null) {
			if(current.data == prev.data) {
				current = current.next;	
				prev.next = current;
			}
			else {
				prev.next = current;
				prev = current;
				current = current.next;
			}
		}
		
		if(current.data == prev.data)
			prev.next = null;
		
	}
	       
	public static void main(String[] args) {
		
		RemoveDuplicates list = new RemoveDuplicates();
		list.addnode(5);
		list.addnode(5);
		list.addnode(5);
		list.addnode(5);
		list.addnode(5);
		list.addnode(5);
		list.addnode(5);

		list.display();
		list.removeduplicates();
		list.display();
		
   }
}
