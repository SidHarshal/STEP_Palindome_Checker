package stack;

public class Stack {
    private char[] stack;
    private int top;
    private int capacity;

    public Stack(int size) {
        capacity = size;
        stack = new char[capacity];
        top = -1; // empty stack
    }

    public void push(char c) {
        if (top == capacity - 1) {
            throw new RuntimeException("Stack overflow!");
        }
        stack[++top] = c;
    }

    public char pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack underflow!");
        }
        return stack[top--];
    }

    public char peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty!");
        }
        return stack[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }

}


