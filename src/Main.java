
public class Main {

    public static void main(String[] args) {

        // 1. Create PetriDish
        PetriDish dish = new PetriDish("My First Lab", 20);

        // 2. Create microbes
        Microbe alpha = new Microbe("Alpha", "Bacteria", 100, 1.0);
        Microbe beta = new Microbe("Beta", "Bacteria", 95, 1.0);
        Microbe gamma = new Microbe("Gamma", "Fungi", 60, 2.0);
        Microbe delta = new Microbe("Delta", "Fungi", 10, 10.0);
        Microbe student = new Microbe("YourName", "Bacteria", 80, 1.0);

        // 3. Test invalid values
        Microbe invalid = new Microbe("", "", 150, 20.0);

        System.out.println("Invalid microbe:");
        System.out.println(invalid);

        // 4. Add microbes to the dish
        dish.add(alpha);
        dish.add(beta);
        dish.add(gamma);
        dish.add(delta);
        dish.add(student);
        dish.add(invalid);

        // 5. Run 8 ticks
        for (int i = 1; i <= 8; i++) {

            System.out.println("\n========== TICK " + i + " ==========");

            int daughters = dish.tick();

            System.out.println("Daughters added: " + daughters);

            dish.printReport();
        }

        // 6. Remove dead microbes
        System.out.println("\nRemoving dead microbes...");

        int removed = dish.removeDead();

        System.out.println("Removed microbes: " + removed);

        // 7. Final results
        System.out.println("\n========== FINAL RESULTS ==========");

        System.out.println(dish);

        System.out.println("Strongest microbe: " + dish.strongest());

        System.out.println("Average energy: " + dish.averageEnergy());
    }
}



