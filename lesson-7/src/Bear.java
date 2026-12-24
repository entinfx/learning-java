public class Bear extends Animal {
    public Bear(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        System.out.println("Bear " + this.getName() + " said: Greetings! I'm a bear!");
    }

    @Override
    public void eat() {
        System.out.println("Bear " + this.getName() + " ate.");
    }

    @Override
    public String getDescription() {
        return "A big brown bear named " + this.getName() + ".";
    }
}
