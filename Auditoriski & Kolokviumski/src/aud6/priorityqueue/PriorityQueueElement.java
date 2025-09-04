package aud6.priorityqueue;

import java.util.Objects;

public class PriorityQueueElement<T> implements Comparable<PriorityQueueElement<T>> {

    private T element;
    private int priority;

    public PriorityQueueElement(T element, int priority) {
        this.element = element;
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "PriorityQueueElement{" +
                "element=" + element +
                ", priority=" + priority +
                '}';
    }

    public T getElement() {
        return element;
    }

    public void setElement(T element) {
        this.element = element;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        PriorityQueueElement<?> that = (PriorityQueueElement<?>) object;
        return priority == that.priority && Objects.equals(element, that.element);
    }

    @Override
    public int hashCode() {
        return Objects.hash(element, priority);
    }

    @Override
    public int compareTo(PriorityQueueElement<T> o) {
        return Integer.compare(this.priority, o.priority);
    }
}
