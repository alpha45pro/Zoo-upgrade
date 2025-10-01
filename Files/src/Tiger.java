import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

// TODO 1.A: IMPLEMENT A SERIALIZABLE INTERFACE

public class Tiger extends Animal implements Walk, Serializable {

    // PROPERTY OF THE TIGER'S STRIPES
    int numberOfStripes;

    // PROPERTY FOR THE TIGER'S SPEED WHEN WALKING OR RUNNING
    int speed;

    // PROPERTY FOR THE SOUND LEVEL WHEN THE TIGER ROARS
    int soundLevel;

    // CLASS CONSTRUCTOR
    public Tiger() {
        super("Tiger");
    }

    // GETTER METHODS
    public int getNumberOfStripes() {
        return numberOfStripes;
    }

    public int getSpeed() {
        return speed;
    }

    public int getSoundLevel() {
        return soundLevel;
    }

    // SETTER METHODS
    public void setNumberOfStripes(int numberOfStripes) {
        this.numberOfStripes = numberOfStripes;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setSoundLevel(int soundLevel) {
        this.soundLevel = soundLevel;
    }

    // METHOD FOR WHEN IT HAS JUST EATEN
    @Override
    public void eatingCompleted() {
        System.out.println("Tiger: I have eaten meat.");
    }

    // METHOD FOR WALKING ALONG WITH ITS SPEED
    @Override
    public void walking() {
        System.out.println("Tiger: I am moving at the speed " + speed);
    }

    // TO STRING METHOD - WILL DISPLAY THE OBJECT INFORMATION
    @Override
    public String toString() {
        return "Tiger{" +
                "numberOfStripes=" + numberOfStripes +
                ", speed=" + speed +
                ", soundLevel=" + soundLevel +
                '}';
    }

    // METHOD TO DESERIALIZE AND DISPLAY THE CONTENT
    public static Tiger deserialize(String fileName) {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            return (Tiger) ois.readObject();
        } catch (IOException | ClassNotFoundException exception) {
            exception.printStackTrace();
            return null;
        }
    }
}
