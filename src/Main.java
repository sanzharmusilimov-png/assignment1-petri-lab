public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 12);

        dish.add(new Microbe("Sanzhar", "E.coli", 90, 1.0));
        dish.add(new Microbe("Nova", "Yeast", 60, 1.5));
        dish.add(new Microbe("Tiny", "E.coli", 45, 0.5));
        dish.add(new Microbe("Luna", "Yeast", 55, 1.0));
        dish.add(new Microbe("Flash", "Yeast", 4, 2.0));
        dish.add(new Microbe("X", "Y", 500, 1.0));
        
        Microbe invalid = new Microbe("", "E.coli", 500, -3.0);
        System.out.println("Invalid input -> " + invalid);

        dish.printReport();

        for (int turn = 1; turn <= 8; turn++) {
            if (turn == 3) {
                dish.feedAll(10);
            }

            int daughters = dish.tick();
            dish.printReport();
            int removed = dish.removeDead();
            System.out.printf("Daughters added: %d | Dead removed: %d%n%n",
                    daughters, removed);
        }

        System.out.println("Final dish: " + dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
