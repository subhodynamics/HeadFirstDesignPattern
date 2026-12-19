public abstract class Human {
    protected Quackbehaviour quackbehaviour;

    public Human() {
    }

    public void performQuack() {
        quackbehaviour.quack();
    }

    public void setQuackbehaviour(Quackbehaviour qb) {
        quackbehaviour = qb;
    }
}