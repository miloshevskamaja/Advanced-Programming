package lab2.circles;

import java.util.ArrayList;
import java.util.List;

public class MovablesCollection {
    private List<Movable> movables;
     static int x_MAXX;
     static final int x_MIN=0;
     static int y_MAXX;
     static final int y_MIN=0;

    public MovablesCollection(int x_MAX, int y_MAX) {
        x_MAXX=x_MAX;
        y_MAXX=y_MAX;
        this.movables=new ArrayList<>();
    }

    public void addMovableObject(Movable m) throws MovableObjectNotFittableException {
        if(m.canFit())
            movables.add(m);
        else{
            MovingCircle circle=(MovingCircle) m;
            throw new MovableObjectNotFittableException(circle.getCurrentXPosition(),circle.getCurrentYPosition(),circle.getRadius());
        }

    }
    public void moveObjectsFromTypeWithDirection(TYPE type,DIRECTION direction){
       for(Movable m:movables){
           if(type.equals(m.getType())){
               try {
                   if (direction.equals(DIRECTION.UP))
                       m.moveUp();
                   if (direction.equals(DIRECTION.DOWN))
                       m.moveDown();
                   if (direction.equals(DIRECTION.LEFT))
                       m.moveLeft();
                   if (direction.equals(DIRECTION.RIGHT))
                       m.moveRight();
               }catch (ObjectCanNotBeMovedException e){
                   System.out.println(e.getMessage());
               }

           }
       }
    }

    public static void setX_MAXX(int x_MAXX) {
        MovablesCollection.x_MAXX = x_MAXX;
    }

    public static void setY_MAXX(int y_MAXX) {
        MovablesCollection.y_MAXX = y_MAXX;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder=new StringBuilder();
        stringBuilder.append(String.format("Collection of movable objects with size %d:\n",movables.size()));
        for(Movable m :movables){
            stringBuilder.append(m.toString());

        }
        return stringBuilder.toString();
    }
}
