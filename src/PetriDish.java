public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;
    public PetriDish(String label, int capacity) {

        this.label = (label == null || label.isBlank())
                ? "dish"
                : label;

        int actualCapacity = (capacity >= 1 && capacity <= 100)
                ? capacity
                : 10;

        this.slots = new Microbe[actualCapacity];

        this.count = 0;
        this.tickNumber = 0;
    }
    public String getLabel() {
        return label;
    }
    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }

    public int getCapacity() {
        return slots.length;
    }
    public boolean add (Microbe m){
        if (m == null || count >= slots.length){
            return false;
        }
        slots[count] = m;
        count ++;
        return true;
    }
    public Microbe get (int index){
        if (index >= 0 && index < count ) {
            return slots[index];
        }
        return null;
    }
    public void feedAll (int portion){
        for (int i = 0; i < count; i++){
            slots[i].eat(portion);
        }
    }
    public int tick() {
        tickNumber++;
        int before = count;
        for (int i = 0; i < before; i++) {
            slots[i].live();
        }
        int daughtersAdd = 0;

        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();
            if (daughter != null) {
                if (add(daughter)) {
                    daughtersAdd++;
                }
            }
        }
        return daughtersAdd;
    }
    public int countAlive(){
        int aliveCount = 0;
        for (int i = 0; i < count; i++){
            if (slots[i].isAlive())
                aliveCount++;
        }
        return aliveCount;
    }

    public Microbe strongest() {
        Microbe strongest = null;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                if (strongest == null ||
                        slots[i].getEnergy() > strongest.getEnergy()) {
                    strongest = slots[i];
                }
            }
        }

        return strongest;

    }
    public double averageEnergy() {
        int totalEnergy = 0;
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                totalEnergy += slots[i].getEnergy();
                aliveCount++;
            }
        }
        if (aliveCount == 0) {
            return 0.0;
        }
        return (double) totalEnergy / aliveCount;
    }
    public int removeDead() {
        int removed = 0;
        int newCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[newCount] = slots[i];
                newCount++;
            } else {
                removed++;
            }
        }
        for (int i = newCount; i < count; i++) {
            slots[i] = null;
        }
        count = newCount;
        return removed;
    }
    public void printReport() {
        System.out.println("===== Petri Dish Report =====");
        System.out.println("Label: " + label);
        System.out.println("Tick: " + tickNumber);
        System.out.println("Alive: " + countAlive());
        System.out.println("Count: " + count);
        System.out.println("Capacity: " + getCapacity());

        for (int i = 0; i < count; i++) {
            System.out.println(slots[i]);
        }

        System.out.println("=============================");
    }
    public String toString() {
        return "PetriDish{label='" + label +
                "', count=" + count +
                ", capacity=" + getCapacity() +
                ", alive=" + countAlive() +
                ", averageEnergy=" +
                String.format("%.1f", averageEnergy()) +
                "}";
    }

}
