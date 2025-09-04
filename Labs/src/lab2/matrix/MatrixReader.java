package lab2.matrix;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Scanner;

public class MatrixReader {
    public static DoubleMatrix read(InputStream inputStream) throws IOException, InsufficientElementsException {

        Scanner scanner=new Scanner(inputStream);
        int m=scanner.nextInt();
        int n=scanner.nextInt();
        double[] array=new double[m*n];

        int i=0;
        while (scanner.hasNext()){
            array[i++]=scanner.nextDouble();
        }
        return new DoubleMatrix(array,m,n);
    }
}
