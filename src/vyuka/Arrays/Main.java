package vyuka.Arrays;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] pole = new int[5];
        Random r = new Random();
        double averageSum = 0;
        for (int i = 0; i < pole.length; i++) {
            double rand = r.nextInt(-10,10);
            pole[i] = (int) rand;
            averageSum += rand;
            if (rand%2==0){
                System.out.println((int) rand);
            }
        }
        Arrays.sort(pole);
        System.out.println(Arrays.toString(pole));
        System.out.println("Max: "+pole[pole.length - 1]);
        System.out.println("Min: "+pole[0]);
        System.out.println("Average: "+averageSum/pole.length);
    }
}