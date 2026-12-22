public class Matrix {
    private double[][] matrix;
    private int height;
    private int width;

    public Matrix(int height, int width) {
        this.matrix = new double[height][width];
        this.height = height;
        this.width = width;

        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                this.matrix[row][col] = Math.floor(Math.random() * 9.0);
            }
        }
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public void addMatrix(Matrix matrix) {
        if (this.matrix != null && matrix != null) {
            if (this.height == matrix.getHeight() && this.width == matrix.getWidth()) {
                for (int row = 0; row < this.height; row++) {
                    for (int col = 0; col < this.width; col++) {
                        this.matrix[row][col] += matrix.matrix[row][col];
                    }
                }
            }
        }
    }

    public void multiply(double number) {
        if (this.matrix != null) {
            for (int row = 0; row < this.height; row++) {
                for (int col = 0; col < this.width; col++) {
                    this.matrix[row][col] *= number;
                }
            }
        }
    }

    public void multiply(Matrix matrix) {
        if (this.matrix != null && matrix != null) {
            if ((this.height == matrix.getHeight()) && (this.width == matrix.getWidth())) {
                for (int row = 0; row < this.height; row++) {
                    for (int col = 0; col < this.width; col++) {
                        this.matrix[row][col] *= matrix.matrix[row][col];
                    }
                }
            } else {
                System.out.println("ERROR: Unable to multiply matrices of mismatching sizes.");
            }
        }
    }

    public void print() {
        for (double[] row : this.matrix) {
            for (double col : row) {
                System.out.printf("%.0f ", col);
            }
            System.out.println();
        }
    }
}
