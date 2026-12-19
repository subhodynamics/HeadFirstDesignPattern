public abstract class Duck {
    Flybehaviour flybehaviour;
    Quackbehaviour quackbehaviour;

    public Duck() { //constructor
    }

    public abstract void display(); //abstract method

    public void performFly() {
        flybehaviour.fly();
    }

    public void performQuack() {
        quackbehaviour.quack();
    }

    public void setFlybehaviour(Flybehaviour fb) {
        flybehaviour = fb;
    }

    public void setQuackbehaviour(Quackbehaviour qb) {
        quackbehaviour = qb;
    }

    public void swim(){
        System.out.println("All ducks float, even decoys!");
    }
}