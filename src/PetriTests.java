public class PetriTests {

        private static int passed = 0;
        private static int failed = 0;

        private static void check(String name, boolean condition) {
            if (condition) {
                passed++;
                System.out.println("PASS " + name);
            } else {
                failed++;
                System.out.println("FAIL " + name);
            }
        }

        public static void main(String[] args) {

            Microbe m1 = new Microbe("Alpha", "Bacteria", 80, 2.0);
            check("Create microbe", m1.getName().equals("Alpha"));


            check("Initial energy", m1.getEnergy() == 80);

            m1.eat(10);
            check("Eat food", m1.getEnergy() == 90);


            m1.eat(100);
            check("Maximum energy", m1.getEnergy() == 100);


            Microbe m2 = new Microbe("Weak", "Bacteria", 1, 10.0);
            m2.live();
            check("Death at zero energy", m2.getEnergy() == 0);


            Microbe m3 = new Microbe("Small", "Bacteria", 50, 1.0);
            check("Cannot divide", !m3.canDivide());


            Microbe m4 = new Microbe("", "Bacteria", 50, 1.0);
            check("Invalid name", m4.getName().equals("microbe"));


            Microbe m5 = new Microbe("Test", "", 50, 1.0);
            check("Invalid species", m5.getSpecies().equals("unknown"));


            Microbe m6 = new Microbe("Test", "Bacteria", 150, 1.0);
            check("Invalid energy", m6.getEnergy() == 50);


            Microbe m7 = new Microbe("Test", "Bacteria", 50, 20.0);
            check("Invalid size", m7.getSize() == 1.0);


            PetriDish dish = new PetriDish("Test Lab", 5);
            check("Create PetriDish",
                    dish.getLabel().equals("Test Lab"));


            Microbe a = new Microbe("A", "Bacteria", 80, 1.0);
            check("Add microbe",
                    dish.add(a));


            check("Dish count",
                    dish.getCount() == 1);


            check("Get microbe",
                    dish.get(0) == a);


            check("Invalid index",
                    dish.get(10) == null);


            check("Count alive",
                    dish.countAlive() == 1);


            Microbe b = new Microbe("B", "Fungi", 95, 1.0);
            dish.add(b);

            check("Strongest microbe",
                    dish.strongest() == b);


            check("Average energy",
                    dish.averageEnergy() == 87.5);


            PetriDish dish2 = new PetriDish("Death Test", 5);

            Microbe dead = new Microbe("Dead", "Bacteria", 1, 10.0);
            dish2.add(dead);
            dish2.tick();

            check("Remove dead",
                    dish2.removeDead() == 1);


            check("Tick number",
                    dish2.getTickNumber() == 1);

            System.out.println("Passed: " + passed);
            System.out.println("Failed: " + failed);
        }
    }
