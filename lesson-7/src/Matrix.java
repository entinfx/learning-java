public class Matrix {
    private double[][] matrix;
    private int height;
    private int width;

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public Matrix(int height, int width) {
        this.matrix = new double[height][width];
        this.height = height;
        this.width = width;

        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                this.matrix[row][col] = Math.random() * 256.0;
            }
        }
    }

    public addMatrix(Matrix matrix) {
        if (this.matrix != null && matrix != null) {
            if (this.matrix.height == matrix.getHeight() && this.matrix.width == matrix.getWidth()) {
                for (int row = 0; row < this.height; row++) {
                    for (int col = 0; col < this.width; col++) {
                        this.matrix[row][col] += matrix[row][col];
                    }
                }
            }
        }
    }

    public multiply(double number) {
        if (this.matrix != null) {
            for (int row = 0; row < this.height; row++) {
                for (int col = 0; col < this.width; col++) {
                    this.matrix[row][col] *= number;
                }
            }
        }
    }

    public void printMatrix() {
        for (double[] row : this.matrix) {
            for (double col : row) {
                System.out.println(col);
            }
        }
    }
}
