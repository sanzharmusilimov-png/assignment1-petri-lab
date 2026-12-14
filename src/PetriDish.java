public class PetriDish {
    public Microbe get(int index) {
        if (index >= 0 && index < count) {
            return slots[index];
        }
        return null;
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    public int tick() {
        tickNumber++;
        int before = count;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        int added = 0;
        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();
            if (daughter != null && add(daughter)) {
                added++;
            }
        }
        return added;
    }

    public int countAlive() {
        int alive = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                alive++;
            }
        }
        return alive;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            Microbe m = slots[i];
            if (m.isAlive() && (best == null || m.getEnergy() > best.getEnergy())) {
                best = m;
            }
        }
        return best;
    }

    public double averageEnergy() {
        int sum = 0;
        int alive = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                sum += slots[i].getEnergy();
                alive++;
            }
        }
        return alive == 0 ? 0.0 : (double) sum / alive;
    }

    public int removeDead() {
        int kept = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[kept] = slots[i];
                kept++;
            }
        }

        int removed = count - kept;
        for (int i = kept; i < count; i++) {
            slots[i] = null;
        }
        count = kept;
        return removed;
    }

    public void printReport() {
        System.out.printf("%s | tick %d | alive %d | count %d | capacity %d%n",
                label, tickNumber, countAlive(), count, slots.length);
        for (int i = 0; i < count; i++) {
            System.out.println(slots[i]);
        }
    }

    @Override
    public String toString() {
        return String.format("%s | %d/%d microbes | %d alive | avg energy %.1f",
                label, count, slots.length, countAlive(), averageEnergy());
    }
    public boolean add(Microbe m) {
        if (m == null || count >= slots.length) {
            return false;
        }

        slots[count] = m;
        count++;
        return true;
    }
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        this.label = (label == null || label.isBlank()) ? "dish" : label;

        if (capacity < 1 || capacity > 100) {
            capacity = 10;
        }
        this.slots = new Microbe[capacity];
        this.count = 0;
        this.tickNumber = 0;
    }

    public String getLabel() {
        return label;
    }

    public int getCapacity() {
        return slots.length;
    }

    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }
}
