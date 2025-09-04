package aud6.weightcontainer;

public interface Weightable extends Comparable<Weightable> {
    double getWeight();

    @Override
    default int compareTo(Weightable other){
        return Double.compare(this.getWeight(),other.getWeight());
    }
}
