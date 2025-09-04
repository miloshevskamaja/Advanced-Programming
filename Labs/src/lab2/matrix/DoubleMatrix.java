package lab2.matrix;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.stream.Collectors;

public final class DoubleMatrix {
    private final double[][] matrix;
    private final int n;
    private final int m;

    DoubleMatrix(double a[], int m, int n) throws InsufficientElementsException {
        this.m=m;
        this.n=n;
        if(a.length<(m*n)){
            throw new InsufficientElementsException();
        }
        int index = a.length - (m*n);

        this.matrix=new double[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                matrix[i][j]=a[index++];
            }
        }
    }
    public String getDimensions(){
        return String.format("[%d x %d]",m,n);
    }
    public int rows(){
        return m;
    }
    public int columns(){
        return n;
    }
    public double maxElementAtRow(int row) throws InvalidRowNumberException {
        if(row<1 || row>m){
            throw new InvalidRowNumberException();
        }
        /*
        double max = matrix[row-1][0];
        for(int i=0;i<n;i++){
            if(matrix[row-1][i]>max){
                max=matrix[row-1][i];
            }
        }
        return max;
         */
        return Arrays.stream(matrix[row - 1])
                .max()
                .orElseThrow();
    }
    public double maxElementAtColumn(int column) throws InvalidColumnNumberException {
        if(column<1 || column>n){
            throw  new InvalidColumnNumberException();
        }
        return Arrays.stream(matrix)
                .mapToDouble(row->row[column-1])
                .max()
                .orElseThrow();
    }
    public double sum(){
        return Arrays.stream(matrix)
                .flatMapToDouble(row-> Arrays.stream(row))
                .sum();
    }

    public double[] toSortedArray(){
        double asc[]=Arrays.stream(matrix)
                .flatMapToDouble(row-> Arrays.stream(row))
                .sorted()
                .toArray();
        double desc[]= new double[asc.length];
        for(int i=0;i<asc.length;i++){
            desc[i]=asc[asc.length-1-i];
        }
        return desc;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder=new StringBuilder();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                stringBuilder.append(String.format("%.2f",matrix[i][j]));
                if(j<n-1) {
                    stringBuilder.append("\t");
                }
            }
            if(i<m-1) {
                stringBuilder.append("\n");
            }
        }
        return stringBuilder.toString();
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        DoubleMatrix that = (DoubleMatrix) object;
        return n == that.n && m == that.m && Arrays.deepEquals(matrix, that.matrix);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(n, m);
        result = 31 * result + Arrays.deepHashCode(matrix);
        return result;
    }
}
