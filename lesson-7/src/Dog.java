public class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        System.out.println("Dog " + this.getName() + " said: Bark!");
    }

    @Override
    public void eat() {
        System.out.println("Cat " + this.getName() + " ate.");
    }

    @Override
    public String getDescription() {
        return "A smelly dog named " + this.getName() + ".";
    }
}
