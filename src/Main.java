public class Main {
    public static void main(String[] args) {
        Microbe bob = new Microbe(90);
        Microbe tom = new Microbe(50);

        System.out.println(bob.hasEnergy());
        System.out.println(bob.canDivide());
        System.out.println(tom.canDivide());

    }
}