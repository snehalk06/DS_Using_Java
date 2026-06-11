package stack;

class myStack{
	int top;
	int max;
	int[] arrmystack;
	
	
	public myStack(int size) {
		// TODO Auto-generated constructor stub
		this.top=-1;
		this.max=size;
		this.arrmystack=new int[max];
	}
	
	void push(int data) {
		if(top==max-1) {
			System.out.println("stack is full");
		}
		else {
			//top++
			//this.arrmystack[top]=data;
			this.arrmystack[++top]=data;
	
		}
	}
	
	int pop() {
		if(top==-1) {
			System.out.println("stack is empty");
			return -1;
		}
		else {
			//top--;
			//int data=this.arrmystack[top--];
			//return data;
		
			return this.arrmystack[top--];
			
		}
	}
	int peep() {
		if(top==-1) {
			System.out.println("stack is empty");
			return -1;
		}
		else {
			return this.arrmystack[top];
			
		}
	}
	
	void display() {
		for(int i=top;i>=0;i--) {
			System.out.println(" "+this.arrmystack[i]);
		}
	}
}

public class stackdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		myStack stack= new myStack(4);
		stack.push(10);
		stack.push(20);
		stack.push(30);
		stack.push(40);
		stack.display();
		System.out.println(" popped   "+stack.pop());
		System.out.println(stack.peep());
	
		
		

	}

}
