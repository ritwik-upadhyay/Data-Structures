package Stack;

public class Traditional_Stack
{
    int[] stack;
    int top;
    int size;

    Traditional_Stack(int size) {
        stack = new int[size];
        this.size = size;
        top = -1;
    }

    void push(int x) {
        if(top == size-1) {
            System.out.println("Stack already full");
        }
        else {
            top++;
            stack[top] = x;
        }
    }

    int pop() {
        int i;
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1; //can also return -100
        } else {
            i = stack[top--];
        }
        return i;
    }

    int peek() {
        if(top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top];
    }

    static void main() {
        Traditional_Stack stack = new Traditional_Stack(5);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        System.out.println(stack.peek());
        System.out.println(stack.pop());
    }
}
