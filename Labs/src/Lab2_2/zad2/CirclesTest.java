package Lab2_2.zad2;

import java.util.*;

class ObjectCanNotBeMovedException extends Exception{
    public ObjectCanNotBeMovedException(int x, int y) {
        super(String.format("Point (%d,%d) is out of bounds",x,y));
    }
}
class MovableObjectNotFittableException extends Exception{
    public MovableObjectNotFittableException(int x, int y, int radius) {
        super(String.format("Movable circle with center (%d,%d) and radius %d can not be fitted into the collection",x,y,radius));
    }
}

enum TYPE {
    POINT,
    CIRCLE
}

enum DIRECTION {
    UP,
    DOWN,
    LEFT,
    RIGHT
}
interface Movable{
    void moveUp() throws ObjectCanNotBeMovedException;
    void moveLeft() throws ObjectCanNotBeMovedException;
    void moveRight() throws ObjectCanNotBeMovedException;
    void moveDown() throws ObjectCanNotBeMovedException;
    int getCurrentXPosition();
    int getCurrentYPosition();
    TYPE getType();
    boolean canFit();
}
class MovablePoint implements Movable{

    private int x;
    private int y;
    private int xSpeed;
    private int ySpeed;

    public MovablePoint(int x, int y, int xSpeed, int ySpeed) {
        this.x = x;
        this.y = y;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    @Override
    public void moveUp() throws ObjectCanNotBeMovedException {
        if(y+ySpeed<MovablesCollection.Y_MAX)
            y=y+ySpeed;
        else throw new ObjectCanNotBeMovedException(x,y+ySpeed);
    }

    @Override
    public void moveLeft() throws ObjectCanNotBeMovedException {
        if(x-xSpeed>=MovablesCollection.X_MIN)
            x=x-xSpeed;
        else throw new ObjectCanNotBeMovedException(x-xSpeed,y);
    }

    @Override
    public void moveRight() throws ObjectCanNotBeMovedException {
        if(x+xSpeed<MovablesCollection.X_MAX)
            x=x+xSpeed;
        else throw new ObjectCanNotBeMovedException(x+xSpeed,y);
    }

    @Override
    public void moveDown() throws ObjectCanNotBeMovedException {
        if(y-ySpeed>MovablesCollection.Y_MIN)
            y=y-ySpeed;
        else throw new ObjectCanNotBeMovedException(x,y-ySpeed);
    }

    @Override
    public int getCurrentXPosition() {
        return x;
    }

    @Override
    public int getCurrentYPosition() {
        return y;
    }

    @Override
    public TYPE getType() {
        return TYPE.POINT;
    }

    @Override
    public boolean canFit() {
        if(x>MovablesCollection.X_MAX)
            return false;
        else if(x<MovablesCollection.X_MIN)
            return false;
        else if(y>MovablesCollection.Y_MAX)
            return false;
        else if(y<MovablesCollection.Y_MIN)
            return false;

        return true;
    }

    @Override
    public String toString() {
        return String.format("Movable point with coordinates (%d,%d)\n",x,y);
    }

    public int getxSpeed() {
        return xSpeed;
    }

    public int getySpeed() {
        return ySpeed;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
class MovableCircle implements Movable{

    private int radius;
    private MovablePoint center;

    public MovableCircle(int radius, MovablePoint center) {
        this.radius = radius;
        this.center = center;
    }

    @Override
    public void moveUp() throws ObjectCanNotBeMovedException {
        if(center.getCurrentYPosition()+center.getySpeed()<MovablesCollection.Y_MAX)
            center.setY(center.getCurrentYPosition()+center.getySpeed());
        else throw new ObjectCanNotBeMovedException(center.getCurrentXPosition(), center.getCurrentYPosition()+center.getySpeed());
    }

    @Override
    public void moveLeft() throws ObjectCanNotBeMovedException {
        if(center.getCurrentXPosition()-center.getxSpeed()>MovablesCollection.X_MIN)
            center.setX(center.getCurrentXPosition()-center.getxSpeed());
        else throw new ObjectCanNotBeMovedException(center.getCurrentXPosition()-center.getxSpeed(), center.getCurrentYPosition());
    }

    @Override
    public void moveRight() throws ObjectCanNotBeMovedException {
        if(center.getCurrentXPosition()+center.getxSpeed()<MovablesCollection.X_MAX)
            center.setX(center.getCurrentXPosition()+center.getxSpeed());
        else throw new ObjectCanNotBeMovedException(center.getCurrentXPosition()+center.getxSpeed(), center.getCurrentYPosition());
    }

    @Override
    public void moveDown() throws ObjectCanNotBeMovedException {
        if(center.getCurrentYPosition()-center.getySpeed()>MovablesCollection.Y_MIN)
            center.setY(center.getCurrentYPosition()-center.getySpeed());
        else throw new ObjectCanNotBeMovedException(center.getCurrentXPosition(), center.getCurrentYPosition()-center.getySpeed());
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
    public TYPE getType() {
        return TYPE.CIRCLE;
    }

    public int getRadius() {
        return radius;
    }

    @Override
    public boolean canFit() {
        if(center.getCurrentXPosition()+radius>MovablesCollection.X_MAX)
            return false;
        else if(center.getCurrentXPosition()-radius<MovablesCollection.X_MIN)
            return false;
        else if(center.getCurrentYPosition()+radius>MovablesCollection.Y_MAX)
            return false;
        else if(center.getCurrentYPosition()-radius<MovablesCollection.Y_MIN)
            return false;

        return true;
    }

    @Override
    public String toString() {
        return String.format("Movable circle with center coordinates (%d,%d) and radius %d\n",center.getCurrentXPosition(),center.getCurrentYPosition(), radius);
    }

}

class MovablesCollection{
    Movable [] movable;
    static int X_MAX;
    static final int X_MIN = 0;
    static int Y_MAX;
    static final int Y_MIN = 0;

    public static void setxMax(int xMax) {
        MovablesCollection.X_MAX = xMax;
    }

    public static void setyMax(int yMax) {
        MovablesCollection.Y_MAX = yMax;
    }

    public MovablesCollection(int x_MAX, int y_MAX) {
        this.movable = new Movable[0];
        X_MAX = x_MAX;
        Y_MAX = y_MAX;
    }
    void addMovableObject(Movable m) throws MovableObjectNotFittableException {
        if(m.canFit()){
            movable = Arrays.copyOf(movable, movable.length+1);
            movable[movable.length-1] = m;
        } else{
             MovableCircle circle = (MovableCircle) m;
            throw new MovableObjectNotFittableException(circle.getCurrentXPosition(), circle.getCurrentYPosition(),circle.getRadius());
        }
    }
    void moveObjectsFromTypeWithDirection(TYPE type, DIRECTION direction){
        for (Movable m : movable){
            if(m.getType().equals(type)){
                try {
                        if (direction.equals(DIRECTION.UP))
                            m.moveUp();
                        if (direction.equals(DIRECTION.DOWN))
                            m.moveDown();
                        if (direction.equals(DIRECTION.LEFT))
                            m.moveLeft();
                        if (direction.equals(DIRECTION.RIGHT))
                            m.moveRight();
                    }
                catch (ObjectCanNotBeMovedException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Collection of movable objects with size %d:\n",movable.length));
        for(Movable m:movable)
            sb.append(m.toString());
        return sb.toString();
    }
}
public class CirclesTest {

    public static void main(String[] args) {

        System.out.println("===COLLECTION CONSTRUCTOR AND ADD METHOD TEST===");
        MovablesCollection collection = new MovablesCollection(100, 100);
        Scanner sc = new Scanner(System.in);
        int samples = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < samples; i++) {
            String inputLine = sc.nextLine();
            String[] parts = inputLine.split(" ");

            int x = Integer.parseInt(parts[1]);
            int y = Integer.parseInt(parts[2]);
            int xSpeed = Integer.parseInt(parts[3]);
            int ySpeed = Integer.parseInt(parts[4]);

            if (Integer.parseInt(parts[0]) == 0) { //point
                try {
                    collection.addMovableObject(new MovablePoint(x, y, xSpeed, ySpeed));
                } catch (MovableObjectNotFittableException e) {
                    System.out.println(e.getMessage());
                }
            } else { //circle
                int radius = Integer.parseInt(parts[5]);
                try {
                    collection.addMovableObject(new MovableCircle(radius, new MovablePoint(x, y, xSpeed, ySpeed)));
                } catch (MovableObjectNotFittableException e) {
                    System.out.println(e.getMessage());                }
            }

        }
        System.out.println(collection.toString());

        System.out.println("MOVE POINTS TO THE LEFT");
        collection.moveObjectsFromTypeWithDirection(TYPE.POINT, DIRECTION.LEFT);
        System.out.println(collection.toString());

        System.out.println("MOVE CIRCLES DOWN");
        collection.moveObjectsFromTypeWithDirection(TYPE.CIRCLE, DIRECTION.DOWN);
        System.out.println(collection.toString());

        System.out.println("CHANGE X_MAX AND Y_MAX");
        MovablesCollection.setxMax(90);
        MovablesCollection.setyMax(90);

        System.out.println("MOVE POINTS TO THE RIGHT");
        collection.moveObjectsFromTypeWithDirection(TYPE.POINT, DIRECTION.RIGHT);
        System.out.println(collection.toString());

        System.out.println("MOVE CIRCLES UP");
        collection.moveObjectsFromTypeWithDirection(TYPE.CIRCLE, DIRECTION.UP);
        System.out.println(collection.toString());


    }


}
