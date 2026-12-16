public class Microbe {
    private int energy;
    private boolean alive;
    public Microbe(int startEnergy) {
        energy = startEnergy;
        alive = true;

    }

    public boolean hasEnergy() {
        return energy > 0;
    }
    public boolean canDivide() {
        return energy >= 80&&alive;
    }

}