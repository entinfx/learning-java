public class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        System.out.println("Cat " + this.getName() + " said: Meow!");
    }

    @Override
    public void eat() {
        System.out.println("Cat " + this.getName() + " ate.");
    }

    @Override
    public String getDescription() {
        return "A fat cat named " + this.getName() + ".";
    }
}
