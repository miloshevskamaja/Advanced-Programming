package aud9;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

class File1 implements Comparable<File1>{
    char folder;
    String name;
    Integer size;
    LocalDateTime creationTime;

    public File1(char folder, String name, Integer size, LocalDateTime creationTime) {
        this.name = name;
        this.size = size;
        this.creationTime = creationTime;
        this.folder=folder;
    }

    public String getName() {
        return name;
    }

    public Integer getSize() {
        return size;
    }

    public LocalDateTime getCreationTime() {
        return creationTime;
    }

    @Override
    public String toString() {
        return String.format("%-10s %5sB %s",name,size,creationTime);
    }

    @Override
    public int compareTo(File1 o) {
        Comparator<File1> comparator= Comparator.comparing(File1::getCreationTime)
                .thenComparing(File1::getName)
                .thenComparing(File1::getSize);

        return comparator.compare(this,o);
    }

    public String getDayAndMonth(){
        return String.format("%s-%d", creationTime.getMonth().toString(),creationTime.getDayOfMonth());
    }
}

class FileSystem1 {
    List<File1> files;

    public FileSystem1() {
        this.files=new ArrayList<>();
    }

    public void addFile(char folder, String name, int size, LocalDateTime createdAt){
        files.add(new File1(folder,name,size,createdAt));
    }
    public List<File1> findAllHiddenFilesWithSizeLessThen(int size){
        return files.stream()
                .filter(file ->file.getName().startsWith("."))
                .filter(file->file.getSize()<size)
                .sorted()
                .collect(Collectors.toList());
    }
    public int totalSizeOfFilesFromFolders(List<Character> folders){
        return files.stream()
                .filter(file ->folders.contains(file.folder))
                .mapToInt(file->file.getSize())
                .sum();
    }

    // po default collectors vrakja HashMap, mozime to da go smenime so linija 79
    public Map<Integer, Set<File1>> byYear(){
        return files.stream().collect(Collectors.groupingBy(
                file-> file.creationTime.getYear(),
                ()-> new TreeMap<>(),
                Collectors.toCollection(TreeSet::new)
        ));
    }
    public Map<String,Long> sizeByMonthAndDay(){
        return files.stream().collect(Collectors.groupingBy(
                file -> file.getDayAndMonth(),
                Collectors.summingLong(file->file.getSize())
        ));
    }





}

public class FileSystemTest1 {
    public static void main(String[] args) {
        FileSystem1 fileSystem = new FileSystem1();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            String[] parts = line.split(":");
            fileSystem.addFile(parts[0].charAt(0), parts[1],
                    Integer.parseInt(parts[2]),
                    LocalDateTime.of(2016, 12, 29, 0, 0, 0).minusDays(Integer.parseInt(parts[3]))
            );
        }
        int action = scanner.nextInt();
        if (action == 0) {
            scanner.nextLine();
            int size = scanner.nextInt();
            System.out.println("== Find all hidden files with size less then " + size);
            List<File1> files = fileSystem.findAllHiddenFilesWithSizeLessThen(size);
            files.forEach(System.out::println);
        } else if (action == 1) {
            scanner.nextLine();
            String[] parts = scanner.nextLine().split(":");
            System.out.println("== Total size of files from folders: " + Arrays.toString(parts));
            int totalSize = fileSystem.totalSizeOfFilesFromFolders(Arrays.stream(parts)
                    .map(s -> s.charAt(0))
                    .collect(Collectors.toList()));
            System.out.println(totalSize);
        } else if (action == 2) {
            System.out.println("== Files by year");
            Map<Integer, Set<File1>> byYear = fileSystem.byYear();
            byYear.keySet().stream().sorted()
                    .forEach(key -> {
                        System.out.printf("Year: %d\n", key);
                        Set<File1> files = byYear.get(key);
                        files.stream()
                                .sorted()
                                .forEach(System.out::println);
                    });
        } else if (action == 3) {
            System.out.println("== Size by month and day");
            Map<String, Long> byMonthAndDay = fileSystem.sizeByMonthAndDay();
            byMonthAndDay.keySet().stream().sorted()
                    .forEach(key -> System.out.printf("%s -> %d\n", key, byMonthAndDay.get(key)));
        }
        scanner.close();
    }
}

// Your code here


