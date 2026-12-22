public class Phone {
    private String number;
    private String model;
    private double weight;

    public Phone() {
        this.number = "N/A";
        this.model = "N/A";
        this.weight = 0.0;
    }

    public Phone(String number, String model) {
        this();

        this.number = number;
        this.model = model;
    }

    public Phone(String number, String model, double weight) {
        this(number, model);

        this.weight = weight;
    }

    public String getNumber() {
        System.out.println(this.number);

        return this.number;
    }

    public String getModel() {
        System.out.println(this.model);

        return this.model;
    }

    public double getWeight() {
        System.out.println(this.weight);

        return this.weight;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void receiveCall(String name) {
        System.out.println("Phone with number " + this.number + " received a call from " + name);
    }

    public void receiveCall(String name, String number) {
        System.out.println("Phone with number " + this.number + " received a call from " + name + " (" + number + ")");
    }

    public void sendMessages(String... messages) {
        System.out.println("Phone with number " + this.number + " sent messages:");

        for (String message : messages) {
            System.out.println(message);
        }
    }
}
