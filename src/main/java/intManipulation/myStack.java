package intManipulation;

public class myStack {
        private int[] data;
        private int top = -1;
    public myStack(int capacity){
        data = new int[capacity];
    }
    private void  push(int value){
        if(top == data.length -1){
            //throw exception
        }
        top = top + 1;
        data[top] = value;
    }
    private int pop(){
        if(top == -1){
            //throw exception
        }
        int value = data[top];
        top = top -1;
        return data[top];
    }
}

