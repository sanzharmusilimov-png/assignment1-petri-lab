public class Microbe {
    @Override
    public String toString() {
        String status = alive ? "alive" : "dead";
        return name + " | " + species + " | gen " + generation
                + " | energy " + energy + " | size " + size + " | " + status;
    }
    public Microbe divide() {
        if (!canDivide()) {
            return null;
        }

        energy = energy / 2;
        int nextGeneration = generation + 1;
        String daughterName = name + "-g" + nextGeneration;
        Microbe daughter = new Microbe(daughterName, species, energy, size);
        daughter.generation = nextGeneration;
        return daughter;
    }
    public boolean canDivide() {
        return alive && energy >= 80;
    }
    public void live() {
        if (!alive) {
            return;
        }

        energy -= metabolism();
        if (energy <= 0) {
            energy = 0;
            alive = false;
        }
    }
    public int metabolism() {
        return (int) Math.ceil(size * 3);
    }
    public boolean eat(int food) {
        if (!alive || food <= 0) {
            return false;
        }

        int remaining = 100 - energy;
        if (food >= remaining) {
            energy = 100;
        } else {
            energy += food;
        }
        return true;
    }
        public boolean setName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }
        this.name = name;
        return true;
    }

    private String name;
        public boolean setSize(double size) {
        if (size >= 0.5 && size <= 10.0) {
            this.size = size;
            return true;
        }
        return false;
    }
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;

    public Microbe(String name, String species, int energy, double size) {
        this.name = (name == null || name.isBlank()) ? "microbe" : name;
        this.species = (species == null || species.isBlank()) ? "unknown" : species;
        this.energy = (energy >= 0 && energy <= 100) ? energy : 50;
        this.size = (size >= 0.5 && size <= 10.0) ? size : 1.0;
        this.generation = 1;
        this.alive = true;
    }

    public Microbe(String name, String species) {
        this(name, species, 50, 1.0);
    }    public String getName() {
        return name;
    }    public String getSpecies() {
        return species;
    }

    public int getEnergy() {
        return energy;
    }

    public double getSize() {
        return size;
    }

    public int getGeneration() {
        return generation;
    }

    public boolean isAlive() {
        return alive;
    }

}


