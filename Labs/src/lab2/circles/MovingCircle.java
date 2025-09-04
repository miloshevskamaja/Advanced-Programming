package lab2.circles;

public class MovingCircle implements Movable{
    private int radius;
    private MovingPoint center;

    public MovingCircle(int radius, MovingPoint center) {
        this.radius = radius;
        this.center = center;
    }

    @Override
    public void moveUp() throws ObjectCanNotBeMovedException {
        if(center.getCurrentYPosition()+center.getySpeed()<MovablesCollection.y_MAXX)
            center.setY(center.getCurrentYPosition()+center.getySpeed());
        else throw new ObjectCanNotBeMovedException(center.getCurrentXPosition(), center.getCurrentYPosition()+center.getySpeed());
    }

    @Override
    public void moveDown() throws ObjectCanNotBeMovedException {
        if(center.getCurrentYPosition()-center.getySpeed()>MovablesCollection.y_MIN)
            center.setY(center.getCurrentYPosition()-center.getySpeed());
        else throw new ObjectCanNotBeMovedException(center.getCurrentXPosition(), center.getCurrentYPosition()-center.getySpeed());
    }

    @Override
    public void moveRight() throws ObjectCanNotBeMovedException {
        if(center.getCurrentXPosition()+center.getxSpeed()<MovablesCollection.x_MAXX)
            center.setX(center.getCurrentXPosition()+center.getxSpeed());
        else throw new ObjectCanNotBeMovedException(center.getCurrentXPosition()+center.getxSpeed(), center.getCurrentYPosition());
    }

    @Override
    public void moveLeft() throws ObjectCanNotBeMovedException {
        if(center.getCurrentXPosition()-center.getxSpeed()>MovablesCollection.x_MIN)
            center.setX(center.getCurrentXPosition()-center.getxSpeed());
        else throw new ObjectCanNotBeMovedException(center.getCurrentXPosition()-center.getxSpeed(),center.getCurrentYPosition());
    }

    @Override
    public int getCurrentXPosition() {
        return center.getCurrentXPosition();
    }

    @Override
    public int getCurrentYPosition() {
        return center.getCurrentYPosition();
    }

    @Override
    public boolean canFit() {
        if(center.getCurrentXPosition()-radius<MovablesCollection.x_MIN)
            return false;
        else if(center.getCurrentYPosition()-radius<MovablesCollection.y_MIN)
            return false;
        else if(center.getCurrentXPosition()+radius>MovablesCollection.x_MAXX)
            return false;
        else if(center.getCurrentYPosition()+radius>MovablesCollection.y_MAXX)
            return false;

        return true;
    }

    @Override
    public TYPE getType() {
        return TYPE.CIRCLE;
    }

    @Override
    public String toString() {
        return String.format("Movable circle with center coordinates (%d,%d) and radius %d\n",center.getCurrentXPosition(),center.getCurrentYPosition(),radius);
    }

    public int getRadius() {
        return radius;
    }

    public MovingPoint getCenter() {
        return center;
    }
}
