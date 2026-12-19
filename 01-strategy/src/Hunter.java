public class Hunter extends Human {
    public Hunter () {
        quackbehaviour = new HumanQuack();
    }
    public void display() {
        System.out.println("I'm a Hunter");
    }
}