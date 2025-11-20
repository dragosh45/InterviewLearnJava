package queue;

public class TestQueueList{
    public static void testQueue() {
        QueueList myQueue=new QueueList();

        myQueue.enqueue(4);
        myQueue.enqueue(5);
        myQueue.enqueue(7);

        myQueue.print();
        myQueue.find(7);
        myQueue.find(2);
        myQueue.dequeue();
    }
}