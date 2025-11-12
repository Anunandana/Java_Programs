
public class Queue {

static class Node{
		
		int data;
		Node next;
		
		public Node(int data) {
			this.data = data;
		}
	}

    public Node front;
    public Node rear;
    
    public void enqueue(int data) {
    	
    	Node newnode = new Node(data);
    	if(rear == null) {
    		front = rear = newnode;
    		return;
    	}
    	
    	rear.next = newnode;
    	rear = newnode;
    }
    
    public void dequeue() {
    	
    	if(front == null) {
    		System.out.println("Queue is empty");
    		return;
    	}
    	front = front.next;
    	if(front == null)
    		front = null;
    }
    
    public void display() {
    	
       Node current = front;
		
		while(current!= null) {
			System.out.print(current.data+" ");
			current = current.next;
		}
    }
    
    public static void main(String[] args) {
    	Queue queue = new Queue();
    	queue.enqueue(1);
    	queue.enqueue(2);
    	queue.enqueue(3);
        queue.display();
        System.out.println();
        queue.dequeue();
        queue.dequeue();

        queue.display();
    }
}
