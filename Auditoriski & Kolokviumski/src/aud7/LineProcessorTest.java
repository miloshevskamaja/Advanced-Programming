package aud7;

import java.io.*;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Line implements Comparable<Line>{
    String line;
    char c;

    public Line(String line, char c) {
        this.line = line;
        this.c = c;
    }

    public int countOcc(){
        /*int count=0;

        for(char character :line.toLowerCase().toCharArray()) {
            if (character == this.c)
                count++;
        }
        return count;

         */

        return (int)line.chars().filter(i->i==c).count();

    }

    @Override
    public String toString() {
        return line;
    }

    @Override
    public int compareTo(Line o) {
        int num= Integer.compare(this.countOcc(),o.countOcc());
        if(num==0)
            return -1;

        return num;
    }
}

class LineProcessor{
    private List<Line> lines;

    LineProcessor() {
    }

    public void readLines(InputStream in, OutputStream out, char c) throws IOException {
        BufferedReader bufferedReader=new BufferedReader(new InputStreamReader(in));
        lines =bufferedReader.lines()
                .map(l->new Line(l,c))
                .collect(Collectors.toList());

        bufferedReader.close();
        Line mostFrequent = lines.stream().max(Comparator.naturalOrder()).orElse(null);

        PrintWriter printWriter=new PrintWriter(out);
        printWriter.println(mostFrequent);
        printWriter.flush();
    }
}

public class LineProcessorTest {
    public static void main(String[] args) {
        LineProcessor lineProcessor=new LineProcessor();
        try {
            lineProcessor.readLines(System.in, System.out,'a');
        } catch (IOException e){
            e.printStackTrace();
        }


    }
}
