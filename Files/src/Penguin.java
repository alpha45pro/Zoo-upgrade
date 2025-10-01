import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

// TODO 1.B: IMPLEMENT A SERIALIZABLE INTERFACE

public class Penguin extends Animal implements Walk, Swim, Serializable {

    // GENERAL VARIABLES (SWIM SPEED, IS SWIMMING, AND WALK SPEED)
    boolean isSwimming;
    int walkSpeed;
    int swimSpeed;

    // BOOLEAN METHOD TO CHECK IF IT IS SWIMMING
    public boolean isSwimming() {
        return isSwimming;
    }

    // SETTER AND GETTER METHODS
    public void setSwimming(boolean swimming) {
        isSwimming = swimming;
    }

    public int getWalkSpeed() {
        return walkSpeed;
    }

    public void setWalkSpeed(int walkSpeed) {
        this.walkSpeed = walkSpeed;
    }

    public int getSwimSpeed() {
        return swimSpeed;
    }

    public void setSwimSpeed(int swimSpeed) {
        this.swimSpeed = swimSpeed;
    }

    // CLASS CONSTRUCTOR
    public Penguin() {
        super("Penguin");
    }

    // METHOD FOR WHAT FOOD IT EATS
    @Override
    public void eatingFood() {
        System.out.println("Penguin: I am eating delicious fish.");
    }

    // METHOD FOR WHEN THE ANIMAL HAS FINISHED EATING
    @Override
    public void eatingCompleted() {
        System.out.println("Penguin: I have eaten fish.");
    }

    // METHOD FOR THE ANIMAL'S SWIMMING
    @Override
    public void swimming() {
        System.out.println("Penguin: I am swimming at the speed " + swimSpeed + " nautical miles per hour");
    }

    // METHOD FOR THE ANIMAL'S WALKING
    @Override
    public void walking() {
        System.out.println("Penguin: I am walking at the speed " + walkSpeed + " mph");
    }

    // TO STRING METHOD - WILL DISPLAY THE OBJECT INFORMATION
    @Override
    public String toString() {
        return "Penguin{" +
                "isSwimming=" + isSwimming +
                ", walkSpeed=" + walkSpeed +
                ", swimSpeed=" + swimSpeed +
                '}';
    }

    // METHOD TO DESERIALIZE AND DISPLAY THE CONTENT
    public static Penguin deserialize(String fileName) {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            return (Penguin) ois.readObject();
        } catch (IOException | ClassNotFoundException exception) {
            exception.printStackTrace();
            return null;
        }
    }
}
