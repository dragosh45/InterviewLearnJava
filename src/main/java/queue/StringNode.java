package queue;

class StringNode{
    public int value;
    public StringNode next;
    public StringNode prev;
    public StringNode(int v){
        value=v;
        next=null;
        prev=null;
    }
    public int getValue(){
        return value;
    }
}