import java.io.Serializable;

abstract public class Animal implements Eat {
    private static final long serialVersionUID = 1L;

    // property representing the name of the animal
    private String nameOfAnimal;

    // property representing the weight of the animal
    private int weight;

    // property representing the height of the animal
    private int height;

    // property representing the age of the animal
    private int age;

    // default constructor
    public Animal() {
        nameOfAnimal = "Unknown Animal";
    }

    // constructor with animal name
    public Animal(String nameOfAnimal) {
        this.nameOfAnimal = nameOfAnimal;

        // set default values: weight = 200, height = 2 feet, age = 5 years
        this.weight = 200;
        this.height = 2;
        this.age = 5;
    }

    // getter and setter methods
    public String getNameOfAnimal() {
        return nameOfAnimal;
    }

    public void setNameOfAnimal(String nameOfAnimal) {
        this.nameOfAnimal = nameOfAnimal;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // method to define generic eating behavior
    @Override
    public void eatingFood() {
        System.out.println("The animal: " + nameOfAnimal + " is eating.");
    }
}
