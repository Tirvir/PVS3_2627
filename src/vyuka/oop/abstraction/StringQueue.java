package vyuka.oop.abstraction;

public class StringQueue {
    QueueLink first, last;

    void enqueue(String toAdd){
        QueueLink link = new QueueLink();
        link.data=toAdd;
        if (first == null){
            first = link;
            last = link;
        } else {
            last.next = link;
            last = link;
        }
    }
    String dequeue(){
        if (first==null) {
        return null;
        }
        else {
        String toReturn = first.data;
        first = first.next;
        return toReturn;
        }
    }
    String peek(){
        if (first == null){
            return null;
        }
        return first.data;
    }
    boolean isEmpty(){
        return first==null;
    }
    int getSize(){
        int sizeCounter = 1;
        QueueLink currentLink = new QueueLink();
        currentLink=first;
        if (isEmpty()){
            return 0;
        }
        while(currentLink.next!=null){
            sizeCounter++;
          currentLink=currentLink.next;
        }
        return sizeCounter;
    }
}
class QueueLink{
    String data;
    QueueLink next;
}