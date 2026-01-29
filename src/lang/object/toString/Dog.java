package lang.object.toString;

public class Dog {
    String dogName;
    int age;

    Dog(String dogName, int age){
        this.dogName = dogName;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "dogName='" + dogName + '\'' +
                ", age=" + age +
                '}';
    }
}
