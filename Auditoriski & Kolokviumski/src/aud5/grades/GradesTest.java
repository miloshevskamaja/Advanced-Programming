package aud5.grades;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class GradesTest {
    public static void main(String[] args) {
        Course course=new Course();
        File inputFile = new File("D:\\III\\Advanced Programming\\Auditoriski\\src\\aud5\\files\\students.txt");
        File outputFile = new File("D:\\III\\Advanced Programming\\Auditoriski\\src\\aud5\\files\\results.txt");

        try {
            course.readData(new FileInputStream(inputFile));
            System.out.println("Printing sorted students to screen");
            course.printSortedData(System.out);

            System.out.println("Printing detailed report to file");
            course.printDetailedData(new FileOutputStream(outputFile));

            System.out.println("Printing grade distribution to screen");
            course.printDistribution(System.out);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
