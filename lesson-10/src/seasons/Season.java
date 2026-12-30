package seasons;

public enum Season {
    WINTER(-12.3),
    SPRING(10.8),
    SUMMER(27.1) {
        @Override
        public String getDescription() {
            return "Warm season.";
        }
    },
    AUTUMN(4.3);

    private final double meanTemperature;

    private Season(double meanTemperature) {
        this.meanTemperature = meanTemperature;
    }

    public double getMeanTemperature() {
        return this.meanTemperature;
    }

    public String getDescription() {
        return "Cold season.";
    }
}
