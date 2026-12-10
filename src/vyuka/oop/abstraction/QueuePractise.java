package vyuka.oop.abstraction;

import java.util.LinkedList;
import java.util.Queue;

public class QueuePractise {

    static void dramaticPause(int n){
        try {
            Thread.sleep(n);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
    StringQueue roulette = new StringQueue();
    roulette.enqueue("Alice");
    roulette.enqueue("Bob");
    roulette.enqueue("Cecil");
    roulette.enqueue("Derek");
    roulette.enqueue("Elise");
    roulette.enqueue("Frank");

        LinkedList<Player> players = new LinkedList<>();
        players.add(new Player("Karel"));
        players.add(new Player("Pepa"));
        players.add(new Player("Franta"));
        players.add(new Player("Mirek"));
        players.add(new Player("Marek"));
    Queue<Player> playerQueue = players;

    while(roulette.getSize()>1){
        String onTurn = roulette.dequeue();
        System.out.println("Aiming at "+ onTurn);
        dramaticPause(500);

        if (Math.random()>((double) 1/6)){
            System.out.println(onTurn + " is lucky this time...");
            roulette.enqueue(onTurn);
        } else {
            System.out.println(onTurn+" has been eliminated...");
        }
    }
        System.out.println(roulette.peek()+" is a winner");
  }
}
class  Player{
    String name;
    int score;
    public Player(String name) {
        this.name = name;
    }
}