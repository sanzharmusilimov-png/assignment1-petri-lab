public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Microbe nova = new Microbe("Nova", "Yeast", 60, 1.5);
        check("size 1.5 costs 5 energy", nova.metabolism() == 5);

        nova.live();
        check("one tick reduces energy from 60 to 55", nova.getEnergy() == 55);

        PetriDish dish = new PetriDish("Lab", 3);
        Microbe parent = new Microbe("Sanzhar", "E.coli", 90, 1.0);
        dish.add(parent);
        dish.add(nova);
        int born = dish.tick();
        Microbe daughter = dish.get(2);
        check("tick adds one daughter with 43 energy",
                born == 1 && daughter != null && daughter.getEnergy() == 43
                && daughter.getGeneration() == 2 && parent.getEnergy() == 43);

        check("strongest is Nova", dish.strongest() == nova);

        // Boundary cases
        Microbe atLimit = new Microbe("A", "Yeast", 80, 1.0);
        check("exactly 80 energy allows division", atLimit.canDivide());

        Microbe belowLimit = new Microbe("B", "Yeast", 79, 1.0);
        check("79 energy prevents division", belowLimit.divide() == null);

        Microbe hungry = new Microbe("C", "Yeast", 0, 1.0);
        boolean aliveAtBirth = hungry.isAlive();
        hungry.live();
        check("zero-energy microbe dies on its first tick",
                aliveAtBirth && !hungry.isAlive() && hungry.getEnergy() == 0);

        nova.eat(Integer.MAX_VALUE);
        check("huge meal caps energy at 100", nova.getEnergy() == 100);

        // Invalid cases
        Microbe invalid = new Microbe(" ", null, 500, -3.0);
        check("invalid constructor values use defaults",
                "microbe".equals(invalid.getName())
                && "unknown".equals(invalid.getSpecies())
                && invalid.getEnergy() == 50 && invalid.getSize() == 1.0);

        check("NaN size is rejected and old size stays",
                !nova.setSize(Double.NaN) && nova.getSize() == 1.5);

        PetriDish empty = new PetriDish("Test", 2);
        check("adding null is rejected",
                !empty.add(null) && empty.getCount() == 0);

        check("invalid indexes return null",
                dish.get(-1) == null && dish.get(dish.getCount()) == null);

        System.out.printf("%d passed, %d failed%n", passed, failed);
    }
}
