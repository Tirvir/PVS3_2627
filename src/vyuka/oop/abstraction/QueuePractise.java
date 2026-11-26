package vyuka.oop.abstraction;

public class QueuePractise {

    public static void main(String[] args) {
    StringQueue roulette = new StringQueue();
    roulette.enqueue("Alice");
    roulette.enqueue("Bob");
    roulette.enqueue("Cecil");
    roulette.enqueue("Derek");
    roulette.enqueue("Elise");
    roulette.enqueue("Frank");

    while(roulette.getSize()>1){
        String onTurn = roulette.dequeue();
        if (Math.random()>0.16){
            roulette.enqueue(onTurn);
        }
    }
    }
}