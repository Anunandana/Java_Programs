import java.util.Scanner;

public class SLinkedList {

	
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
		System.out.println("Node added");
	}
	
	void deletenode(int data) {
		
		Node temp = head, prev = null;
		
		if(temp==null) {
			System.out.println("Empty");
			return;
		}
		
		
		
		if(temp.data == data && temp.next==null) {
			head = null;
			System.out.println("Deleted");
			return;
		}
		
		
		if(temp.data == data && temp.next!=null) {
			head = temp.next;
			System.out.println("Deleted");
			return;
		}
		
		while(temp.data!=data && temp!=null) {
			prev=temp;
			temp=temp.next;
		}
		
		if(temp==null) {
			System.out.println("Data not found");
			return;
		}
		
		if(temp==tail) {
			tail=prev;
			prev.next=null;
			return;
		}
		
		prev.next=temp.next;
		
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
	}
	
	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		SLinkedList list = new SLinkedList();
		int ch,data;
		
		do {
		System.out.print("\n1. Add a node\n 2. Delete a node\n3. Display\n4. Exit\nEnter your choice: ");
	    ch = sc.nextInt();	
	    if(ch==1) {
	    	System.out.print("Enter data :");
	    	data = sc.nextInt();
	    	list.addnode(data);
	    }
	    else if(ch==2) {
	    	if(head==null) {
	    		System.out.println("Empty");
	    		continue;
	    	}
	    	System.out.print("Enter data to be deleted: ");
	    	data=sc.nextInt();
	    	list.deletenode(data);
	    }
	    else if(ch==3)
	    	list.display();
		}while(ch!=0);
		
		System.out.print("Linkedlist elements are: ");
		list.display();
	}
	
	
}
