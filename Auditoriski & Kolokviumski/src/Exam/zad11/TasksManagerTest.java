package Exam.zad11;

import java.io.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentMap;
import java.util.stream.Collectors;


class DeadlineNotValidException extends Exception{
    public DeadlineNotValidException(String deadline) {
        super(String.format("The deadline %s has already passed",deadline));
    }
}
interface ITask{
    LocalDateTime getDeadline();
    int getPriority();

}

class Task implements ITask{
    String name;
    String description;

    public Task(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getDeadline() {
        return LocalDateTime.MAX;
    }

    public int getPriority() {
        return Integer.MAX_VALUE;
    }

    @Override
    public String toString() {
        return "Task{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'';
    }
}

abstract class TaskDecorator implements ITask{
    ITask wrappedTask;

    public TaskDecorator(ITask wrappedTask) {
        this.wrappedTask = wrappedTask;
    }
}

class DeadLineDecorator extends TaskDecorator{
    LocalDateTime deadline;

    public DeadLineDecorator(ITask wrappedTask, LocalDateTime deadline) throws DeadlineNotValidException {
        super(wrappedTask);
        if(deadline.isBefore(LocalDateTime.of(2020,6,2,23,59,59,59)))
            throw new DeadlineNotValidException(deadline.toString());
        this.deadline=deadline;
    }

    @Override
    public LocalDateTime getDeadline() {
        return deadline;
    }

    @Override
    public int getPriority() {
        return wrappedTask.getPriority();
    }

    @Override
    public String toString() {
        return wrappedTask.toString() + ", deadline="+deadline;
    }
}
class PriorityDecorator extends TaskDecorator{
    int priority;

    public PriorityDecorator(ITask wrappedTask, int priority) {
        super(wrappedTask);
        this.priority=priority;
    }

    @Override
    public LocalDateTime getDeadline() {
        return wrappedTask.getDeadline();
    }

    @Override
    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return wrappedTask.toString() + ", priority="+priority;
    }
}


class TaskManager{
    Map<String, List<ITask>> tasks;

    public TaskManager() {
        this.tasks=new HashMap<>();
    }
    public ITask readITask(String line) throws DeadlineNotValidException {
        String [] parts = line.split(",");
        ITask task = new Task(parts[1],parts[2]);
        if(parts.length==4 || parts.length==5){
            if(parts[3].length()>2){
                task = new DeadLineDecorator(task, LocalDateTime.parse(parts[3]));
            } else{
                task = new PriorityDecorator(task, Integer.parseInt(parts[3]));
            }
        }
        if(parts.length==5){
            task = new PriorityDecorator(task, Integer.parseInt(parts[4]));
        }
        return task;
    }

    public void readTasks(InputStream inputStream){
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

        List<String> taskList = bufferedReader.lines().collect(Collectors.toList());

        for(String line:taskList){
            try {
                String[] parts = line.split(",");
                ITask task = readITask(line);
                tasks.putIfAbsent(parts[0], new ArrayList<>());
                tasks.get(parts[0]).add(task);
            } catch (DeadlineNotValidException e){
                System.out.println(e.getMessage());
            }
        }

    }
    public void printTasks(OutputStream os, boolean includePriority, boolean includeCategory){
        PrintWriter printWriter = new PrintWriter(os);

        Comparator<ITask> comparator;


        if (includePriority) {
            comparator = Comparator.comparing(ITask::getPriority).thenComparing(task ->Duration.between(LocalDateTime.now(),task.getDeadline()).toSeconds());
        } else{
            comparator= Comparator.comparing(task ->Duration.between(LocalDateTime.now(),task.getDeadline()).toSeconds());

        }

        if(includeCategory){
           tasks.entrySet().forEach(e->{
               printWriter.println(e.getKey().toUpperCase());
               e.getValue().stream().sorted(comparator).forEach(v->printWriter.println(v.toString()+"}"));
           });
        } else {
            tasks.values().stream()
                    .flatMap(List::stream)
                    .sorted(comparator)
                    .forEach(v->printWriter.println(v.toString()+"}"));
        }

        printWriter.flush();
    }
}

public class TasksManagerTest {

    public static void main(String[] args) {

        TaskManager manager = new TaskManager();

        System.out.println("Tasks reading");
        manager.readTasks(System.in);
        System.out.println("By categories with priority");
        manager.printTasks(System.out, true, true);
        System.out.println("-------------------------");
        System.out.println("By categories without priority");
        manager.printTasks(System.out, false, true);
        System.out.println("-------------------------");
        System.out.println("All tasks without priority");
        manager.printTasks(System.out, false, false);
        System.out.println("-------------------------");
        System.out.println("All tasks with priority");
        manager.printTasks(System.out, true, false);
        System.out.println("-------------------------");

    }
}
