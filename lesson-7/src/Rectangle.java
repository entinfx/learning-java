public class Rectangle extends Shape {
    private double width;
    private double height;
    private double positionX;
    private double positionY;

    public Rectangle(String color, double width, double height, double positionX, double positionY) {
        super(color);

        this.width = width;
        this.height = height;
        this.positionX = positionX;
        this.positionY = positionY;
    }

    public double getWidth() {
        return this.width;
    }

    public double getHeight() {
        return this.height;
    }

    public double getPositionX() {
        return this.positionX;
    }

    public double getPositionY() {
        return this.positionY;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setPositionX(double positionX) {
        this.positionX = positionX;
    }

    public void setPositionY(double positionY) {
        this.positionY = positionY;
    }

    @Override
    public void draw() {
        System.out.println("Drew a rectangle with parameters:");
        System.out.println("Color: " + super.getColor());
        System.out.println("Width: " + this.getWidth());
        System.out.println("Height: " + this.getHeight());
        System.out.println("Position X: " + this.getPositionX());
        System.out.println("Position Y: " + this.getPositionY());
    }
}
