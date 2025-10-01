import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

// TODO 1.C: IMPLEMENT A SERIALIZABLE INTERFACE

public class Dolphin extends Animal implements Swim, Serializable {

    private static final long serialVersionUID = 2L;

    // property for the color of the dolphin
    String color;

    // property for the swimming speed of the dolphin
    int swimmingSpeed;

    // constructor of the class
    public Dolphin() {
        super("Dolphin");
    }

    // getter and setter methods
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getSwimmingSpeed() {
        return swimmingSpeed;
    }

    public void setSwimmingSpeed(int swimmingSpeed) {
        this.swimmingSpeed = swimmingSpeed;
    }

    // method that defines what food the dolphin eats
    @Override
    public void eatingFood() {
        System.out.println("Dolphin: I am eating delicious fish.");
    }

    // method that indicates the dolphin has finished eating
    @Override
    public void eatingCompleted() {
        System.out.println("Dolphin: I have eaten fish.");
    }

    // method for swimming behavior
    @Override
    public void swimming() {
        System.out.println("Dolphin: I am swimming at the speed " + swimmingSpeed);
    }

    // method to return a string representation of the object
    @Override
    public String toString() {
        return "Dolphin{" +
                "color='" + color + '\'' +
                ", swimmingSpeed=" + swimmingSpeed +
                '}';
    }

    // method to deserialize a Dolphin object from a file
    public static Dolphin deserialize(String fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            return (Dolphin) ois.readObject();
        } catch (IOException | ClassNotFoundException exception) {
            exception.printStackTrace();
            return null;
        }
    }
}
