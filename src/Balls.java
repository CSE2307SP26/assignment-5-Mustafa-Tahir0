public class Balls {
    private double positionX;
    private double positionY;
    private double velocityX;
    private double velocityY;
    private double radius;

    public Balls(double radius, double upperVelocityBound, double lowerVelocityBound) {
        this.radius = radius;
        this.positionX = Math.random();
        this.positionY = Math.random();
        this.velocityX = Math.random() * (upperVelocityBound - lowerVelocityBound) + lowerVelocityBound;
        this.velocityY = Math.random() * (upperVelocityBound - lowerVelocityBound) + lowerVelocityBound;
    }

    public void updateBallVelocity() {
        positionX = positionX + velocityX;
        positionY = positionY + velocityY;
        if(positionX + radius > 1 || positionX - radius < 0) {
            positionX = -positionX;
        }
        if(positionY + radius > 1 || positionY - radius < 0) {
            positionY = -positionY;
        }
    }

    public double getRadius() {
        return this.radius;
    }

    public double getPositionX() {
        return this.positionX;
    }

    public double getPositionY() {
        return this.positionY;
    }

    public double getVelocityX() {
        return this.velocityX;
    }

    public void setVelocityX(double newVelocityX) {
        this.velocityX = newVelocityX;
    }

    public double getVelocityY() {
        return this.velocityY;
    }

    public void setVelocityY(double newVelocityY) {
        this.velocityY = newVelocityY;
    }

    
}
