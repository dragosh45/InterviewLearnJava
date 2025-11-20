package queue;

class QueueList{
    StringNode back;
    StringNode front;
    public QueueList(){
        back=null;
        front=null;
    }
    public void enqueue(int value){
        StringNode n = new StringNode(value);
        if(back==null){
            front=n;
        }
        else{
            n.next=back;
            back.prev=n;}
        back=n;
    }
    public int dequeue(){
        int temp=front.value;
        front=front.prev;
        if(front==null){
            back=null;
        }else{
            front.next=null;
        }
        return temp;
    }
    public void print(){
        while(back!=null){
            System.out.println(back.getValue());
            back=back.next;
        }
    }
    public boolean find(int nr){
        while(back!=null){
            if(back.getValue()==nr)
                return true;
            back=back.next;
        }
        return false;

    }
}