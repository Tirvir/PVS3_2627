package vyuka.oop.abstraction;

import java.util.LinkedList;
import java.util.Queue;

public class QueueRacing {

    private static final int LAP_COUNT = 10;

    public static int getLapCount(){
        return LAP_COUNT;
    }

    public static void main(String[] args) {
        /*
        TODO:

        3. Simulujte závod na 10 kol.
           - Odeberte první vozidlo z fronty.
           - Pokud má dostatek energie, absolvuje
             jedno kolo a spotřebuje příslušnou
             část energie.
           - Pokud nemá dostatek energie, dobije
             baterii o hodnotu chargingSpeed.
           - Vozidlo nemůže během jednoho tahu
             současně nabíjet a absolvovat kolo.
           - Baterii nelze nabít nad její kapacitu.
           - Vozidlo následně zařaďte na konec fronty.
           - Pokud vozidlo dokončilo všech 10 kol,
             již ho do fronty nevracejte.
           - Závod končí, jakmile všechna vozidla
             dorazí do cíle.

        4. Na konci závodu vypište:
           - výsledné pořadí vozidel,
           - počet nabíjení každého vozidla,
           - celkovou spotřebovanou energii
             každého vozidla,
           - zbývající energii každého vozidla,
           - celkový počet tahů závodu.

        Pro potřeby úkolu si můžete třídu
        ElectricCar upravit dle potřeb.
        */

        Queue<ElectricCar> cars = new LinkedList<>();
        cars.add(new ElectricCar("Tesla", 100, 25, 30));
        cars.add(new ElectricCar("Porsche", 120, 35, 45));
        cars.add(new ElectricCar("BMW", 80, 15, 20));
        cars.add(new ElectricCar("Audi", 90, 20, 35));
        cars.add(new ElectricCar("Hyundai", 60, 10, 15));
        cars.add(new ElectricCar("Mercedes", 110, 30, 50));

        while (!cars.isEmpty()) {
            ElectricCar current = cars.poll();
            if (current.getBatteryCapacity()>=current.getConsumption()){
                current.setBatteryCapacity(current.getBatteryCapacity() - current.getConsumption());
                current.setLaps(current.getLaps()+1);
            } else {
                current.Charge();
            }
            cars.offer(current);
        }
    }

}
class ElectricCar{
    private String name;
    private int batteryCapacity, consumption, chargingSpeed, laps;
    private final int MAX_CAPACITY;



    public void Charge(){
        int remainingLaps = QueueRacing.getLapCount()-getLaps();

    }
    public ElectricCar(String name, int batteryCapacity, int consumption, int chargingSpeed) {
        this.name = name;
        this.batteryCapacity = batteryCapacity;
        this.consumption = consumption;
        this.chargingSpeed = chargingSpeed;
        MAX_CAPACITY = batteryCapacity;
        laps=0;
    }

    @Override
    public String toString() {
        return "ElectricCar{" +
                "name='" + name + '\'' +
                ", batteryCapacity=" + batteryCapacity +
                ", consumption=" + consumption +
                ", chargingSpeed=" + chargingSpeed +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(int batteryCapacity) {
        if (batteryCapacity>MAX_CAPACITY){
            this.batteryCapacity = MAX_CAPACITY;
        } else this.batteryCapacity = Math.max(batteryCapacity, 0);
    }

    public int getConsumption() {
        return consumption;
    }

    public void setConsumption(int consumption) {
        this.consumption = consumption;
    }

    public int getChargingSpeed() {
        return chargingSpeed;
    }

    public void setChargingSpeed(int chargingSpeed) {
        this.chargingSpeed = chargingSpeed;
    }

    public int get_MAX_CAPACITY() {
        return MAX_CAPACITY;
    }
    public int getLaps() {
        return laps;
    }

    public void setLaps(int laps) {
        this.laps = laps;
    }
}