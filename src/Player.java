public class Player {
    private double positionX;
    private double positionY;
    private double playerSpeed;
    private double radius;

    enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    public Player(double radius, double playerSpeed) {
        this.radius = radius;
        this.positionX = 0.5;
        this.positionY = 0.5;
        this.playerSpeed = playerSpeed;
    }

    public void updatePositionX(Direction direction) {
        switch(direction) {
            case UP: 
                positionY = positionY + playerSpeed;
            case DOWN:
                positionY = positionY - playerSpeed;
            case LEFT:
                positionX = positionX - playerSpeed;
            case RIGHT:
                positionX = positionX + playerSpeed;
        }
        if(positionX > 1) {
            positionX = 1;
        }
        if(positionX < 0) {
            positionX = 0;
        }
        if(positionY > 1) {
            positionY = 1;
        }
        if(positionY < 0) {
            positionY = 0;
        }
    }
}
