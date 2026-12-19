public class MiniDuckSimulator {
    public static void main(String[] args) {
        Duck mallard = new MallardDuck();
        Duck modelDuck = new ModelDuck();
        Human human = new Hunter();

        mallard.display();
        mallard.performFly();
        mallard.performQuack();

        modelDuck.display();
        modelDuck.performFly();
        modelDuck.performQuack();
        modelDuck.setFlybehaviour(new FlyWithWings());
        modelDuck.performFly();
        modelDuck.setQuackbehaviour(new Squeak());
        modelDuck.performQuack();
        modelDuck.setFlybehaviour(new FlyRocketPowered());
        modelDuck.performFly();
        modelDuck.setQuackbehaviour(new HumanQuack());
        human.performQuack();
    }
}