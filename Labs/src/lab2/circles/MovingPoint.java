package lab2.circles;

public class MovingPoint implements Movable{
    private int x;
    private int y;
    private int xSpeed;
    private int ySpeed;

    public MovingPoint(int x, int y, int xSpeed, int ySpeed) {
        this.x = x;
        this.y = y;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    @Override
    public void moveUp() throws ObjectCanNotBeMovedException {
        if(y+ySpeed<MovablesCollection.y_MAXX)
            y+=ySpeed;
        else
            throw new ObjectCanNotBeMovedException(x,y+ySpeed);
    }

    @Override
    public void moveDown() throws ObjectCanNotBeMovedException {
        if(y-ySpeed>MovablesCollection.y_MIN)
            y-=ySpeed;
        else throw new ObjectCanNotBeMovedException(x,y-ySpeed);
    }

    @Override
    public void moveRight() throws ObjectCanNotBeMovedException {
        if(x+xSpeed<MovablesCollection.x_MAXX)
            x+=xSpeed;
        else throw new ObjectCanNotBeMovedException(x+xSpeed,y);
    }

    @Override
    public void moveLeft() throws ObjectCanNotBeMovedException {
        if(x-xSpeed>MovablesCollection.x_MIN)
            x-=xSpeed;
        else throw new ObjectCanNotBeMovedException(x-xSpeed,y);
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
    public boolean canFit() {
        if(x > MovablesCollection.x_MAXX)
            return false;
        else if(y> MovablesCollection.y_MAXX)
            return false;
        else if(x<MovablesCollection.x_MIN)
            return false;
        else if(y<MovablesCollection.y_MIN)
            return false;

        return true;
    }

    @Override
    public TYPE getType() {
        return TYPE.POINT;
    }

    @Override
    public String toString() {
        return String.format("Movable point with coordinates(%d,%d)\n",x,y);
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
