public class Circle extends Shape {
    private double radius;
    private double positionX;
    private double positionY;

    public Circle(String color, double radius, double positionX, double positionY) {
        super(color);

        this.radius = radius;
        this.positionX = positionX;
        this.positionY = positionY;
    }

    public double getRadius() {
        return this.radius;
    }

    public double getPositionX() {
        return this.positionX;
    }

    public double getPositionY() {
        return this.positionY;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public void setPositionX(double positionX) {
        this.positionX = positionX;
    }

    public void setPositionY(double positionY) {
        this.positionY = positionY;
    }

    @Override
    public void draw() {
        System.out.println("Drew a circle with parameters:");
        System.out.println("Color: " + super.getColor());
        System.out.println("Radius: " + this.getRadius());
        System.out.println("Position X: " + this.getPositionX());
        System.out.println("Position Y: " + this.getPositionY());
    }
}
