public class MallardDuck extends Duck {
    public MallardDuck() {
        flybehaviour = new FlyWithWings();
        quackbehaviour = new Quack();
    }

    public void display() {
        System.out.println("I'm a real Mallard duck");
    }
}