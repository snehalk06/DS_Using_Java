package Queue;

class myQueue{
	int front;
	int max;
	int []myqueue;
	int end;
	
	public myQueue(int size) {
		// TODO Auto-generated constructor stub
		this.max=size;
		this.front=-1;
		this.end=-1;
		this.myqueue=new int[max];
	}
	
	void push(int data) {
		if(end==max-1) {
			System.out.println("Queue is full");
		}
		
		if(front==-1) {
			front=0;
		}
		else {
			this.myqueue[++end]=data;
		}
	}
	
	
	int pop() {
		if(front==-1 && end==-1) {
			System.out.println("Queue is Empty");
			return -1;
		}
		else {
			return this.myqueue[front++];
		}
	}
	
	int peep() {
		if(front==-1 && end==-1) {
			System.out.println("Queue is empty");
			return -1;
		}
		else {
			return this.myqueue[front];
		}
	}
	
	void display() {
	for(int i=front;i<=max-1;i++) {
		System.out.print("  "+this.myqueue[i]);
	}
	}
}

public class Queuedemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		myQueue queue=new myQueue(6);
		queue.push(10);
		queue.push(20);
		queue.push(30);
		queue.push(40);
		queue.push(50);
		queue.push(60);
		
		queue.display();

	}

}
